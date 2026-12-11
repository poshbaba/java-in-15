from pathlib import Path
import json,subprocess,tempfile,os,unittest,threading,http.server,shutil
import yaml
ROOT=Path(__file__).resolve().parents[1];JAVA=Path(os.environ['JAVA_HOME'])/'bin' if os.environ.get('JAVA_HOME') else Path(shutil.which('javac')).parent
class OfflineChecks(unittest.TestCase):
 def test_all_shell_syntax(self):
  for p in ROOT.rglob('*.sh'):subprocess.run(['bash','-n',str(p)],check=True)
 def test_configuration_contracts(self):
  for p in ROOT.rglob('*.json'):json.loads(p.read_text())
  for p in list(ROOT.rglob('*.yml'))+list(ROOT.rglob('*.yaml')):self.assertIsInstance(yaml.safe_load(p.read_text()),dict)
  stack=json.loads((ROOT/'labs/aws-lab.json').read_text());r=stack['Resources']
  self.assertFalse(r['Database']['Properties']['PubliclyAccessible']);self.assertEqual(0,r['Service']['Properties']['DesiredCount'])
  self.assertEqual('/32',stack['Parameters']['TrustedCidr']['AllowedPattern'][-3:])
  self.assertEqual('IMMUTABLE',r['Repository']['Properties']['ImageTagMutability'])
  statements=r['DeliveryRole']['Properties']['AssumeRolePolicyDocument']['Statement'];self.assertIn('StringEquals',statements[0]['Condition'])
  workflow=(ROOT/'workflows/aws-delivery.yml').read_text();self.assertIn('id-token: write',workflow);self.assertIn("github.ref == 'refs/heads/main'",workflow);self.assertNotIn('AWS_SECRET_ACCESS_KEY',workflow)
  self.assertLess(workflow.index('scripts/push-ecr.sh'),workflow.index('scripts/deploy-ecs.sh'))
 def test_task_renderer(self):
  with tempfile.TemporaryDirectory() as t:
   t=Path(t);source=t/'task.json';dest=t/'next.json';data={'family':'course','taskDefinitionArn':'read-only','revision':2,'containerDefinitions':[{'name':'api','image':'old'},{'name':'sidecar','image':'preserve'}]};source.write_text(json.dumps(data))
   subprocess.run(['python3',str(ROOT/'scripts/render-task.py'),str(source),'registry/image@sha256:'+'a'*64,str(dest)],check=True)
   r=json.loads(dest.read_text());self.assertNotIn('revision',r);self.assertNotIn('taskDefinitionArn',r);self.assertTrue(r['containerDefinitions'][0]['image'].endswith('a'*64));self.assertEqual('preserve',r['containerDefinitions'][1]['image']);self.assertEqual(data,json.loads(source.read_text()))
   self.assertNotEqual(0,subprocess.run(['python3',str(ROOT/'scripts/render-task.py'),str(source),'registry/image:latest',str(dest)],capture_output=True).returncode)
   data['containerDefinitions']=[{'name':'other','image':'old'}];source.write_text(json.dumps(data));self.assertNotEqual(0,subprocess.run(['python3',str(ROOT/'scripts/render-task.py'),str(source),'registry/image@sha256:'+'a'*64,str(dest)],capture_output=True).returncode)
 def test_health_probe(self):
  class Handler(http.server.BaseHTTPRequestHandler):
   code=200;body=b'UP'
   def do_GET(self):self.send_response(self.code);self.end_headers();self.wfile.write(self.body)
   def log_message(self,*a):pass
  with tempfile.TemporaryDirectory() as t:
   subprocess.run([str(JAVA/'javac'),'--release','21','-d',t,str(ROOT/'labs/HealthProbe.java')],check=True)
   server=http.server.ThreadingHTTPServer(('127.0.0.1',0),Handler);thread=threading.Thread(target=server.serve_forever,daemon=True);thread.start()
   try:
    for code,body,expected in [(200,b'UP',True),(200,b'DOWN',False),(503,b'UP',False)]:
     Handler.code=code;Handler.body=body;r=subprocess.run([str(JAVA/'java'),'-cp',t,'HealthProbe',f'http://127.0.0.1:{server.server_port}/health'],capture_output=True,timeout=10);self.assertEqual(expected,r.returncode==0)
   finally:server.shutdown();server.server_close();thread.join()
 def test_deployment_gate_with_mock_aws(self):
  # Exercises script decisions only. No AWS CLI or cloud account is contacted.
  for mode,expected in [('healthy',0),('rollback',1),('unhealthy',1)]:
   with tempfile.TemporaryDirectory() as t:
    t=Path(t);(t/'scripts').mkdir();(t/'bin').mkdir()
    for n in ['deploy-ecs.sh','render-task.py']:shutil.copy2(ROOT/'scripts'/n,t/'scripts'/n)
    fake=t/'bin/aws';fake.write_text('''#!/usr/bin/env python3
import sys,os,json
from pathlib import Path
a=sys.argv[1:];op=a[:2];state=Path(os.environ['FAKE_STATE'])
if op==['ecs','describe-services']:
 count=int(state.read_text()) if state.exists() else 0;state.write_text(str(count+1));print('arn:previous' if count==0 or os.environ['FAKE_MODE']=='rollback' else 'arn:next')
elif op==['ecs','describe-task-definition']:print(json.dumps({'family':'course','revision':1,'taskDefinitionArn':'arn:previous','containerDefinitions':[{'name':'api','image':'old'}]}))
elif op==['ecr','describe-images']:print('sha256:'+'a'*64)
elif op==['ecs','register-task-definition']:
 path=a[a.index('--cli-input-json')+1][7:];d=json.loads(Path(path).read_text());assert '@sha256:' in d['containerDefinitions'][0]['image'];assert 'revision' not in d;print('arn:next')
elif op==['ecs','list-tasks']:print('arn:task')
elif op==['ecs','describe-tasks']:print('UNHEALTHY' if os.environ['FAKE_MODE']=='unhealthy' else 'HEALTHY')
elif op in [['ecs','update-service'],['ecs','wait']]:pass
else:raise SystemExit('Unexpected mock operation '+str(op))
''');fake.chmod(0o755)
    # Preserve access to python3 while replacing only the AWS executable.
    env=dict(os.environ,PATH=str(t/'bin')+':'+os.environ['PATH'],FAKE_STATE=str(t/'state'),FAKE_MODE=mode,AWS_REGION='us-east-1',ECS_CLUSTER='course',ECS_SERVICE='service',ECR_REPOSITORY_URI='123456789012.dkr.ecr.us-east-1.amazonaws.com/course',IMAGE_VERSION='test')
    r=subprocess.run(['bash',str(t/'scripts/deploy-ecs.sh')],env=env,capture_output=True,text=True,timeout=15);self.assertEqual(expected,r.returncode,(mode,r.stderr,r.stdout))
 def test_access_boundary_and_record_immutability(self):
  with tempfile.TemporaryDirectory() as t:
   t=Path(t)
   for variant in ['demo','solution']:
    service=ROOT/f'episodes/day-32-access-modifiers/{variant}/src/main/java/com/buildwithposh/service/DeploymentService.java'
    caller=t/'Intruder.java';caller.write_text('import com.buildwithposh.service.DeploymentService; public class Intruder { public static void main(String[] a){new DeploymentService().format("booking-api");}}')
    r=subprocess.run([str(JAVA/'javac'),'--release','21','-d',str(t),str(service),str(caller)],capture_output=True);self.assertNotEqual(0,r.returncode)
   record=ROOT/'episodes/day-36-records/solution/src/main/java/ApplicationSummary.java';caller=t/'Intruder.java';caller.write_text('public class Intruder {void change(){ApplicationSummary a=new ApplicationSummary("booking-api","QA",20,19);a.name="changed";}}')
   self.assertNotEqual(0,subprocess.run([str(JAVA/'javac'),'--release','21','-d',str(t),str(record),str(caller)],capture_output=True).returncode)
if __name__=='__main__':
 suite=unittest.defaultTestLoader.loadTestsFromTestCase(OfflineChecks);r=unittest.TextTestRunner(verbosity=2).run(suite)
 report={'checks_run':r.testsRun,'failures':len(r.failures),'errors':len(r.errors),'live_docker_executed':False,'live_aws_executed':False,'github_workflow_executed':False,'scope':'Offline syntax, structure, health probe, compiler-negative cases and mocked AWS script control flow; not a live container/cloud deployment.'}
 (ROOT/'verification/Offline-Checks.json').write_text(json.dumps(report,indent=2)+'\n');raise SystemExit(not r.wasSuccessful())
