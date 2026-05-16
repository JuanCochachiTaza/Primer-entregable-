document.addEventListener("DOMContentLoaded", function () {
    const chatButton = document.querySelector(".chat-button");

    if (chatButton) {
        chatButton.addEventListener("click", function () {
            alert("Hola, somos Caja Metropolitana de Lima. ¿En qué podemos ayudarte?");
        });
    }
});
