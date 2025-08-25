# Movie Reviews – Docker & Cloud Computing

## Inleiding
Dit project is ontwikkeld in het kader van het vak **Docker & Cloud Computing**.  
Het doel was om een eenvoudige full-stack applicatie op te zetten en deze stapsgewijs te containeriseren, te orkestreren en te automatiseren met moderne cloudtechnologieën.

De gekozen case is een **Movie Reviews applicatie** bestaande uit drie services:

- **Frontend**: een statische webapplicatie die films en reviews toont. De frontend draait op **Nginx** en gebruikt een reverse proxy om alle `/api` requests door te sturen naar de backend.
- **Backend**: een **Spring Boot** applicatie die de REST-API aanbiedt voor films en reviews.
- **Database**: een **PostgreSQL** database waarin de films, reviewers en reviews opgeslagen worden. De database gebruikt een persistent volume zodat data behouden blijft over container-restarts heen.

De architectuur ziet er als volgt uit:

``````
Browser → http://localhost (poort 80)
 └──> Frontend (Nginx)
 └── /api/* → Backend (poort 8080)
 └── JDBC → PostgreSQL (poort 5432)
``````

In dit document wordt stap voor stap beschreven hoe deze applicatie gerealiseerd werd:
1. **Docker**: containerisatie en lokaal opzetten via Docker Compose.  
2. **Kubernetes**: uitrollen naar een cluster met Deployments, Services en Ingress.  
3. **Helm**: gebruik van Helm charts om de K8s-configuratie beheersbaar te maken.  
4. **Monitoring**: toevoegen van observatie met Prometheus en Grafana.  
5. **CI/CD**: opzetten van een pipeline voor automatische build en deployment.



---

## 1. Docker

Dockerfile aanmaken voor elke omgeving:

**Frontend:**

``````dockerfile
FROM nginx:alpine
# Static site
COPY public/ /usr/share/nginx/html/
# Template + entrypoint
COPY nginx.conf.template /etc/nginx/templates/nginx.conf.template
COPY entrypoint.sh /entrypoint.sh
RUN chmod +x /entrypoint.sh
EXPOSE 80
ENTRYPOINT ["/entrypoint.sh"]
``````

Maakt gebruik van nginx voor de frontend.
`entrypoint.sh` wordt gebruikt om nginx.conf aan te maken aan de hand van de backend url die via env wordt meegegeven (in de `docker-compose.yml`).

**Backend:**

```dockerfile
#
# Build stage
#
FROM eclipse-temurin:20-jdk-jammy AS build
ENV HOME=/usr/app
RUN mkdir -p $HOME
WORKDIR $HOME
ADD . $HOME
RUN --mount=type=cache,target=/root/.m2 ./mvnw -f $HOME/pom.xml clean package -DskipTests

#
# Package stage
#
FROM eclipse-temurin:20-jre-jammy
ARG JAR_FILE=/usr/app/target/*.jar
COPY --from=build $JAR_FILE /app/runner.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/runner.jar"]

```

Backend is een java springboot api.

Opgezet in deze stages voor kleinere images.

**Database:**

``````dockerfile
FROM postgres:15
ENV POSTGRES_DB=reviewsdb
ENV POSTGRES_USER=admin
ENV POSTGRES_PASSWORD=admin
ENV POSTGRES_HOST_AUTH_METHOD=trust
``````

Simpele postgres dockerfile

**Docker-compose.yml**

Opstarten alle containers:

```cmd
docker-compose up -d
```

![image-20250824205957273](C:\Users\mfs761\repos\Docker - Cloud\docs\images\image-20250824205957273.png)

Checken alle 3 de services runnen:

```
docker-compose ps
```

![image-20250824211303115](C:\Users\mfs761\AppData\Roaming\Typora\typora-user-images\image-20250824211303115.png)

## 2. K8S

**Minikube:**

![image-20250825095836976](C:\Users\mfs761\AppData\Roaming\Typora\typora-user-images\image-20250825095836976.png)

Toegankelijk frontend (+backend via die proxy)

![image-20250825100134555](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825100309820.png)

![image-20250825100134555](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825100134555.png)

## 3. Helm

2 Omgevingen:
![image-20250825104149086](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825104149086.png)

![image-20250825104203843](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825104203843.png)

![image-20250825110004861](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825110004861.png)

(gebruikt 2 verschillend tags voor frontend images)

## 4. Monitoring

Add monitoring:

```
kubectl create ns monitoring
helm upgrade --install monitoring prometheus-community/kube-prometheus-stack -n monitoring
```

![image-20250825110746843](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825110746843.png)

![image-20250825110856202](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825110856202.png)

![image-20250825111559597](C:\Users\mfs761\repos\Docker - Cloud\docs\image-20250825111559597.png)

