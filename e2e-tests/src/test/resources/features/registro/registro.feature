# language: es
@registro
Característica: Registro de nuevos usuarios
  Como visitante del sistema
  Quiero validar las reglas del formulario de registro
  Para asegurar que los datos cumplan con la política de HU-02

  @registro @validacion
  Escenario: Registro fallido por contraseñas que no coinciden
    Dado que estoy en la página de registro
    Cuando completo el formulario de registro con contraseñas que no coinciden
    Entonces debería ver un mensaje de registro que contenga "no coinciden"

  @registro @validacion
  Escenario: Registro fallido por campos obligatorios vacíos
    Dado que estoy en la página de registro
    Cuando completo el formulario de registro con "", "" y ""
    Entonces debería ver un mensaje de registro que contenga "obligatorios"
