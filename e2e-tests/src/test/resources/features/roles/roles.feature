# language: es
@roles
Característica: Gestión de roles
  Como administrador del sistema
  Quiero poder crear, listar y eliminar roles
  Para controlar los permisos de los usuarios

  Antecedentes:
    Dado que estoy en la página de inicio de sesión
    Cuando ingreso las credenciales "admin@supplychain.local" y "CambiarInmediatamente2026!"
    Entonces debería ver el dashboard

  @roles @crear
  Escenario: Crear un nuevo rol
    Dado que estoy en la sección de roles
    Cuando creo un nuevo rol con nombre único
    Entonces el rol creado debería aparecer en la lista de roles
    Y debería ver un mensaje de roles que contenga "creado"

  @roles @crear @descripcion
  Escenario: Crear un rol con descripción
    Dado que estoy en la sección de roles
    Cuando creo un rol con nombre "AuditorQA" y descripción "Rol con permisos de auditoría"
    Entonces el rol creado debería aparecer en la lista de roles

  @roles @eliminar
  Escenario: Eliminar un rol creado
    Dado que estoy en la sección de roles
    Cuando creo un nuevo rol con nombre único
    Entonces el rol creado debería aparecer en la lista de roles
    Y elimino el rol creado
    Entonces el rol creado no debería aparecer en la lista de roles
