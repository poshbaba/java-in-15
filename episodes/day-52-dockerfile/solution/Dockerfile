FROM eclipse-temurin:21-jre-jammy
WORKDIR /opt/course
RUN groupadd --system course && useradd --system --gid course --no-create-home course
COPY target/deployment-manager.jar app.jar
COPY probe/ /opt/probe/
USER course
EXPOSE 8080
HEALTHCHECK --interval=15s --timeout=8s --start-period=60s --retries=3 CMD ["java","-cp","/opt/probe","HealthProbe"]
ENTRYPOINT ["java","-jar","app.jar"]
