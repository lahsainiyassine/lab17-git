# Lab 17 Git : Déploiement d'une Architecture Microservices sur Kubernetes

Dépôt : `https://github.com/lahsainiyassine/lab17-git`

Architecture Kubernetes complète dans le namespace `microservices-lab` : `user-service` (`:8081`), `product-service` (`:8082`), `order-service` (`:8083`) avec Services `ClusterIP`, `NodePort` (`30081`), sondes `/actuator/health` (`livenessProbe`, `readinessProbe`) et limites CPU/mémoire.

## Commandes principales

```bash
kubectl apply --dry-run=client -f k8s-manifests/
kubectl apply -f k8s-manifests/
kubectl scale deployment product-service -n microservices-lab --replicas=4
```

## Captures d'écran d'exécution

### 1. Appels inter-services live (`/orders`) et sonde `/actuator/health`
![Appels inter-services live (`/orders`) et sonde `/actuator/health`](screenshots/01-microservices-live-et-probes.png)

### 2. Validation des 8 manifests Kubernetes dans `microservices-lab`
![Validation des 8 manifests Kubernetes dans `microservices-lab`](screenshots/02-kubectl-dry-run-8-manifests.png)

### 3. Deployment avec `livenessProbe`, `readinessProbe`, `resources` et `NodePort`
![Deployment avec `livenessProbe`, `readinessProbe`, `resources` et `NodePort`](screenshots/03-probes-resources-et-gateway-nodeport.png)
