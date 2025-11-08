# Frontend multi-stage Dockerfile
FROM node:18-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci --silent
COPY . .
RUN npm run build

FROM nginx:stable-alpine
COPY --from=build /app/build /usr/share/nginx/html
# optional: copy a custom nginx.conf if needed
EXPOSE 80
CMD ["nginx","-g","daemon off;"]
