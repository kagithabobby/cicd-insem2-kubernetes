Kubernetes deployment files for Tours & Travels project

Overview
- Namespace: travel-booking
- MySQL: mysql Deployment + PVC
- Backend: tours-backend Deployment + Service (expects image your-registry/tours-backend:latest)
- Frontend: tours-frontend Deployment + Service (expects image your-registry/tours-frontend:latest)
- Ingress: path /api -> backend, / -> frontend (requires an ingress controller, e.g. nginx)

Quick local deploy (minikube/kind)
1. Build the images.
   - Backend (from project root):
     cd travel_booking_backend
     docker build -t tours-backend:local .
   - Frontend:
     cd travel_booking_frontend
     docker build -t tours-frontend:local .

   If you're using minikube, load images into the cluster:
     minikube image load tours-backend:local
     minikube image load tours-frontend:local

   For kind:
     kind load docker-image tours-backend:local
     kind load docker-image tours-frontend:local

   Or push images to a registry and update manifests (replace your-registry/... tags).

2. Apply manifests:
   kubectl apply -f k8s/00-namespace.yaml
   kubectl apply -f k8s/10-mysql-secret.yaml
   kubectl apply -f k8s/20-mysql-pvc.yaml
   kubectl apply -f k8s/30-mysql-deployment.yaml
   kubectl apply -f k8s/40-backend-deployment.yaml
   kubectl apply -f k8s/50-frontend-deployment.yaml
   kubectl apply -f k8s/60-ingress.yaml

3. Access the app:
   - If using minikube with ingress enabled, run:
       minikube tunnel
     then visit http://<minikube-ip>/
   - Or port-forward the frontend service:
       kubectl -n travel-booking port-forward svc/tours-frontend 8080:80
     and open http://localhost:8080

Notes & next steps
- Replace image placeholders `your-registry/...` with actual image names and push them to a registry.
- Ensure an ingress controller (nginx, traefik) is installed to use the Ingress manifest.
- The MySQL root password is currently set to the secret value in `k8s/10-mysql-secret.yaml` (stringData). For production, encode as base64 or let your CI handle secrets.
- Consider a StatefulSet for MySQL for production readiness and set resource requests/limits.
- Optionally add liveness/readiness improvements and HorizontalPodAutoscaler manifests.
