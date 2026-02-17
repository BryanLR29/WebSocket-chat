let ws, currentUser;

// Al presionar Conectar se llamara este metodo
function connect() {

  ws = new WebSocket("ws://localhost:8080/hello");

  ws.onmessage = function (e) {
    console.log(e);
    printMessage(e.data);
  };

  document.getElementById("connectButton").disabled = true;
  document.getElementById("connectButton").value = "Connected";
  document.getElementById("name").disabled = true;

  currentUser = document.getElementById("name").value;
  console.log(currentUser);
}

// Esta funcion se encarga de imprimir el mensaje en el navegador
function printMessage(data) {

  let messages = document.getElementById("messages");
  let messageData = JSON.parse(data);

  let newMessage = document.createElement("div");
  newMessage.className = "incoming-message";
  newMessage.innerHTML = messageData.name + " : " + messageData.message;

  messages.appendChild(newMessage);
}

// Esta funcion maneja la funcionalidad de envi<r el mensaje al websocket
function sendToGroupChat() {

  if (ws == undefined) return;

  let messageText = document.getElementById("message").value;
  document.getElementById("message").value = "";

  let name = document.getElementById("name").value;

  let messageObject = {
    name: name,
    message: messageText,
  };

  let messages = document.getElementById("messages");

  let newMessage = document.createElement("div");
  newMessage.innerHTML = messageText + " : " + currentUser;
  newMessage.className = "outgoing-message";
  messages.appendChild(newMessage);
  
  //Funciones incorporadas Send se utiliza para el objeto que creemos

  ws.send(JSON.stringify(messageObject));
}
