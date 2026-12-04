// Comprueba el usuario y la contrasena
function iniciarSesion() {
    const nombreUsuario = document.getElementById("campo-usuario").value;
    const contrasenaUsuario = document.getElementById("campo-contrasena").value;
    const mensajeError = document.getElementById("mensaje-error");

    let usuarioCorrecto = false;

    // Usuario administrador
    if (nombreUsuario === "A_koldo" && contrasenaUsuario === "koldo123") {
        usuarioCorrecto = true;
    }

    // Usuario empleado
    if (nombreUsuario === "E_Hajar" && contrasenaUsuario === "hajar123") {
        usuarioCorrecto = true;
    }

    // Usuario cliente
    if (nombreUsuario === "C_Mohammed" && contrasenaUsuario === "mohammed123") {
        usuarioCorrecto = true;
    }

    // Si los datos son correctos entra el catalogo
    if (usuarioCorrecto) {
        sessionStorage.setItem("usuarioActual", nombreUsuario);
        window.location.href = "../data/xml/datos.xml";
    } else {
        mensajeError.textContent = "Usuario o contraseña incorrectos";
    }
}