# Lab 16 Git : Déploiement d'une Application Spring Boot sur Kubernetes

Dépôt : `https://github.com/lahsainiyassine/lab16-git`

Application Spring Boot (`/` & `/owners` + Actuator `/actuator/health`) avec `Dockerfile`, manifests `k8s/deployment.yaml` (`replicas: 2`) et `k8s/service.yaml` (`LoadBalancer`), validation `kubectl --dry-run=client`, mise à l'échelle et rollback.

## Commandes principales

```bash
.\mvnw.cmd clean package
kubectl apply --dry-run=client -f k8s/deployment.yaml -f k8s/service.yaml
kubectl rollout undo deployment/spring-boot-deployment
```

## Captures d'écran d'exécution

### 1. Exécution live `/owners` et `/actuator/health`
![Exécution live `/owners` et `/actuator/health`](screenshots/01-api-spring-owners-et-health.png)

### 2. Manifests `deployment.yaml` / `service.yaml` et validation `kubectl`
![Manifests `deployment.yaml` / `service.yaml` et validation `kubectl`](screenshots/02-manifests-k8s-et-dry-run.png)

### 3. Workflow Scaling, Rolling Update et Rollback Kubernetes
![Workflow Scaling, Rolling Update et Rollback Kubernetes](screenshots/03-scaling-rolling-update-rollback.png)
