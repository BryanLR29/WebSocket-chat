# WebSocket Chat - Spring Boot

## 📖 Descripción
Este proyecto implementa una aplicación de chat en tiempo real usando Spring Boot y WebSocket.
Permite que múltiples usuarios se conecten simultáneamente e intercambien mensajes instantáneamente sin necesidad de recargar la página.

## 🚀 Tecnologías Utilizadas
- Java 17+
- Spring Boot
- Spring WebSocket
- Thymeleaf
- HTML5
- JavaScript

## ⚙️ Cómo Funciona
1. El usuario accede a:
   http://localhost:8080
2. La conexión WebSocket se establece en:
   ws://localhost:8080/hello
3. Cuando un usuario envía un mensaje:
   - El servidor lo recibe
   - El mensaje se transmite a todos los usuarios conectados
   - Todos los clientes lo reciben en tiempo real

## 📂 Estructura del Proyecto
- `WebSocketConfig` → Habilita y registra el endpoint WebSocket
- `SocketConnectionHandler` → Maneja conexiones y transmisión de mensajes
- `HomeController` → Carga la interfaz del chat
- `client.html` → Interfaz de usuario del chat
- `app.js` → Lógica del cliente WebSocket

## 🧠 Concepto Clave
WebSocket proporciona comunicación bidireccional y persistente entre cliente y servidor, a diferencia de REST que sigue un modelo petición-respuesta.

## 📸 Requisitos Entregados
- Enlace al repositorio de GitHub
- Conexión exitosa de WebSocket en Postman
- Capturas de pantalla del navegador con 3 usuarios conectados enviando mensajes

## 📚 Referencias
Este proyecto fue desarrollado siguiendo la guía de GeeksforGeeks:
[Spring Boot WebSocket Tutorial](https://www.geeksforgeeks.org/springboot/spring-boot-web-socket/)

## 👨‍💻 Autor
Bryan López
