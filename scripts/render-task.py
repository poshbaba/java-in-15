import json,sys
from pathlib import Path
source,image,dest=sys.argv[1:]
if '@sha256:' not in image:raise SystemExit('Deploy an immutable image digest')
task=json.loads(Path(source).read_text())
allowed={'family','taskRoleArn','executionRoleArn','networkMode','containerDefinitions','volumes','placementConstraints','requiresCompatibilities','cpu','memory','pidMode','ipcMode','proxyConfiguration','inferenceAccelerators','ephemeralStorage','runtimePlatform','enableFaultInjection'}
task={k:v for k,v in task.items() if k in allowed}
containers=[c for c in task['containerDefinitions'] if c['name']=='api']
if len(containers)!=1:raise SystemExit('Expected exactly one api container')
containers[0]['image']=image
Path(dest).write_text(json.dumps(task,indent=2)+'\n')
