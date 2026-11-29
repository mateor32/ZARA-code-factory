# language: es
@catalogo
Característica: Gestión del catálogo (categorías y templates)
  Como administrador del sistema
  Quiero poder crear categorías y templates
  Para organizar el catálogo de productos

  Antecedentes:
    Dado que estoy en la página de inicio de sesión
    Cuando ingreso las credenciales "admin@supplychain.local" y "CambiarInmediatamente2026!"
    Entonces debería ver el dashboard

  @categorias @crear
  Escenario: Crear una nueva categoría con nombre único
    Dado que estoy en la sección de categorías
    Cuando creo una categoría con nombre único
    Entonces la categoría creada debería aparecer en la lista de categorías
    Y debería ver un mensaje de categorías que contenga "creada"

  @categorias @crear
  Escenario: Crear una categoría con nombre explícito
    Dado que estoy en la sección de categorías
    Cuando creo una categoría llamada "Ropa Deportiva QA"
    Entonces la categoría creada debería aparecer en la lista de categorías

  @templates @validacion
  Escenario: No se puede crear un template sin categoría (regla de negocio)
    Dado que estoy en la sección de templates
    Cuando creo un template con nombre único
    Entonces debería ver un mensaje de templates que contenga "categoría"

  @templates @flujo-completo
  Escenario: Crear categoría y template asociado
    Dado que estoy en la sección de categorías
    Cuando creo una categoría llamada "Accesorios QA"
    Entonces la categoría creada debería aparecer en la lista de categorías
    Dado que estoy en la sección de templates
    Cuando creo un template con nombre "Cinturón QA" y categoría "Accesorios QA"
    Entonces el template creado debería aparecer en la lista de templates
