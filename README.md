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

<img width="1280" height="800" alt="01-api-spring-owners-et-health" src="https://github.com/user-attachments/assets/fd88b737-fd40-4215-bfee-abd25e56ac55" />
<img width="1920" height="1020" alt="03-scaling-rolling-update-rollback" src="https://github.com/user-attachments/assets/4f604b6c-8d0d-41da-9187-87b6e7c06570" />
<img width="1920" height="1020" alt="02-manifests-k8s-et-dry-run" src="https://github.com/user-attachments/assets/6935b2ca-0733-4731-8876-bfa6b09636ef" />
