FROM node:22-alpine AS build
WORKDIR /app
COPY sources/frontend/package.json sources/frontend/package-lock.json ./
RUN npm ci
COPY sources/frontend/ ./
RUN npm run build

FROM nginx:stable-alpine
COPY frontend/nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/hackathon-practica-frontend/browser/ /usr/share/nginx/html/
EXPOSE 80
