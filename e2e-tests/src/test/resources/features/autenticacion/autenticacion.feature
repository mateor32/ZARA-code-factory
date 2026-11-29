# language: es
@autenticacion
Característica: Autenticación de usuarios en ZARA Supply Chain
  Como usuario del sistema
  Quiero poder iniciar y cerrar sesión
  Para acceder de forma segura a las funcionalidades

  @login @exitoso
  Escenario: Inicio de sesión exitoso con credenciales válidas
    Dado que estoy en la página de inicio de sesión
    Cuando ingreso las credenciales "admin@supplychain.local" y "CambiarInmediatamente2026!"
    Entonces debería ver el dashboard

  @login @fallido
  Escenario: Inicio de sesión fallido con contraseña incorrecta
    Dado que estoy en la página de inicio de sesión
    Cuando ingreso las credenciales "admin@supplychain.local" y "ContrasenaMala1234"
    Entonces debería ver un mensaje de login que contenga "credenciales"

  @login @fallido
  Escenario: Inicio de sesión fallido con campos vacíos
    Dado que estoy en la página de inicio de sesión
    Cuando ingreso las credenciales "" y ""
    Entonces debería ver un mensaje de login que contenga "completar"

  @logout
  Escenario: Cerrar sesión desde el dashboard
    Dado que estoy en la página de inicio de sesión
    Cuando ingreso las credenciales "admin@supplychain.local" y "CambiarInmediatamente2026!"
    Y cierro la sesión
    Entonces debería volver a la página de inicio de sesión
