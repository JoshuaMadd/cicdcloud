# Project Documentatie

## Inhoudsopgave

- [Project Documentatie](#project-documentatie)
  - [Inhoudsopgave](#inhoudsopgave)
  - [Inleiding](#inleiding)
  - [1. Docker Build](#1-docker-build)
  - [2. Docker Compose](#2-docker-compose)
  - [3. Minikube](#3-minikube)
  - [4. Cloud Deployment](#4-cloud-deployment)
    - [4.1 Creating cluster.](#41-creating-cluster)
  - [Conclusie](#conclusie)

## Inleiding

Dit project richt zich op het ontwikkelen en implementeren van een reviewsysteem voor films. Het systeem bestaat uit een backend, gebouwd met Spring Boot, en een frontend, ontwikkeld met React Native. De backend beheert de gegevens van films, recensies en recensenten, terwijl de frontend een gebruiksvriendelijke interface biedt voor gebruikers om films te bekijken en recensies te schrijven.

## 1. Docker Build
Om de Docker images te bouwen en te runnen voor de backend, frontend en database, voer de volgende stappen uit:

1. **Backend**:

   - Navigeer naar de backend directory:
     ```sh
     cd backend
     ```
   - Bouw de Docker image:
     ```sh
     docker build -t backend-image .
     ```
   - Run de Docker container:
     ```sh
     docker run -p 8080:8080 backend-image
     ```

2. **Frontend**:

   - Navigeer naar de frontend directory:
     ```sh
     cd frontend
     ```
   - Bouw de Docker image:
     ```sh
     docker build -t frontend-image .
     ```
   - Run de Docker container:
     ```sh
     docker run -p 80:80 frontend-image
     ```

3. **Database**:
   - Navigeer naar de database directory:
     ```sh
     cd db
     ```
   - Bouw de Docker image:
     ```sh
     docker build -t db-image .
     ```
   - Run de Docker container (in dit vb zonder volume):
     ```sh
     docker run -p 5432:5432 db-image
     ```

## 2. Docker Compose

Documenteer hier het gebruik van Docker Compose. Voeg duidelijke screenshots en voldoende uitleg toe.

## 3. Minikube

Files in K8S folder:

...

```sh
kubectl apply -f .\k8s\
```

## 4. Cloud Deployment

### 4.1 Creating cluster.
Ik heb gekozen voor aws. Om een EKS cluster te maken heb ik het volgende cmd ingegeven:
```powershell
eksctl create cluster
    --name my-eks-cluster \
    --region eu-central-1 \
    --nodegroup-name worker-nodes \
    --nodes 3 \
    --nodes-min 3 \
    --node-type t3.micro \
    --managed
```


## Conclusie

Geef een samenvatting van het project en de belangrijkste leerpunten.
