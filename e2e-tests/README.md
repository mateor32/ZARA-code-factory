# ZARA Supply Chain - Pruebas E2E (Serenity BDD + Screenplay + Cucumber)

Proyecto de automatización end-to-end del frontend de **ZARA Supply Chain**, construido con **Serenity BDD**, el patrón **Screenplay** y **Cucumber + Gherkin en inglés**.

El frontend bajo prueba (ubicado en `../frontend`) consume la API pública
`http://localhost:8081`.

---

## Stack

| Componente       | Versión  |
|------------------|----------|
| Java             | 21       |
| Gradle           | 8.10     |
| Serenity BDD     | 4.2.x    |
| Cucumber         | 7.18.x   |
| Selenium         | 4.23.x   |
| JUnit Platform   | 5.11.x   |

---

## Estructura

```
e2e-tests/
├── build.gradle
├── settings.gradle
├── serenity.conf
└── src/
    ├── main/java/com/zara/e2e/
    │   ├── interactions/     Wait, ClearAndType, WaitForMessage
    │   ├── tasks/            Login, Logout, RegisterUser, NavigateTo,
    │   │                     CreateRole, DeleteRole, CreateCategory, CreateTemplate
    │   ├── questions/        TheMessage, TheUserList, TheRoleList, TheCategoryList,
    │   │                     TheCurrentPage, TheElementIsVisible
    │   ├── userinterfaces/   LoginPage, RegisterPage, DashboardPage, UsersPage,
    │   │                     RolesPage, CategoriesPage, TemplatesPage
    │   ├── models/           TestData (datos únicos por timestamp + AtomicInteger)
    │   └── utils/            Constants, ActorMemory
    └── test/
        ├── java/com/zara/e2e/
        │   ├── runners/
        │   │   ├── authentication/AuthenticationRunner.java
        │   │   ├── registration/RegistrationRunner.java
        │   │   ├── roles/RolesRunner.java
        │   │   └── catalog/CatalogRunner.java
        │   └── stepdefinitions/
        │       ├── Hooks.java                 (@Before/@After: OnlineCast, actor, limpieza)
        │       ├── ScenarioData.java
        │       ├── authentication/AuthenticationStepDefinition.java
        │       ├── registration/RegistrationStepDefinition.java
        │       ├── roles/RolesStepDefinition.java
        │       └── catalog/CatalogStepDefinition.java
        └── resources/features/
            ├── authentication/authentication.feature
            ├── registration/registration.feature
            ├── roles/roles.feature
            └── catalog/catalog.feature
```

---

## Flujos E2E

| # | Módulo (`-Pmodule`) | Flujo | Escenarios |
|---|---------------------|-------|------------|
| 1 | `authentication` | Login exitoso → dashboard | Successful login with valid credentials |
| 2 | `authentication` | Login fallido (contraseña incorrecta / campos vacíos) | Failed login with wrong password · Failed login with empty fields |
| 3 | `authentication` | Login → logout → vuelve al login | Log out from the dashboard |
| 4 | `registration` | Validaciones del formulario de registro | Failed registration because passwords do not match · ... required fields are empty |
| 5 | `roles` | Login → crear rol → aparece en lista | Create a new role · Create a role with a description |
| 6 | `roles` | Login → crear rol → eliminar rol → ya no aparece | Delete a created role |
| 7 | `catalog` | Login → crear categoría → aparece en lista | Create a new category with a unique name · ... with an explicit name |
| 8 | `catalog` | Login → template sin categoría → rechazado (regla de negocio) | A template cannot be created without a category |
| 9 | `catalog` | Login → crear categoría → crear template asociado → aparece en lista | Create a category and an associated template |

Total: 4 features, 13 escenarios. Los textos esperados en los mensajes
(`"credenciales"`, `"creada"`, `"no coinciden"`, ...) siguen en español porque
son los textos que muestra el frontend.

---

## Requisitos previos

- JDK 21
- Gradle (o usar el wrapper del proyecto raíz si se agrega)
- Google Chrome instalado (el driver se descarga automáticamente)
- Frontend local en 8080 y API local en 8081, con PostgreSQL disponible.

### Servir el frontend localmente

Desde la carpeta `frontend/`:

```bash
# Opción 1: con Python
python -m http.server 8080

# Opción 2: con Node (npx serve)
npx serve -l 8080 .
```

Para apuntar a otra URL se usa:

```bash
./gradlew test -Dapp.base.url=http://localhost:5173
```

---

## Credenciales de prueba

Las credenciales no están en los features ni en el código. Se leen del archivo
`e2e-tests/.env`, que git ignora:

```bash
cp .env.example .env
# luego completa E2E_ADMIN_EMAIL y E2E_ADMIN_PASSWORD en .env
```

También se pueden pasar como variables de entorno o con `-De2e.admin.email=...`
y `-De2e.admin.password=...`, que tienen prioridad sobre el `.env`. Si faltan,
la prueba falla con `Missing test credential ...`. La contraseña se escribe con
la interacción `TypeSecret`, que no la muestra en el reporte de Serenity.

---

## Ejecución de pruebas

```bash
# Todos los features
./gradlew.bat clean test aggregate --rerun-tasks

# Filtrando por tags
./gradlew.bat clean test aggregate -Pmodule=authentication --rerun-tasks
./gradlew.bat clean test aggregate -Pmodule=registration --rerun-tasks
./gradlew.bat clean test aggregate -Pmodule=roles --rerun-tasks
./gradlew.bat clean test aggregate -Pmodule=catalog --rerun-tasks

# Con pausa demo (útil para presentaciones)
./gradlew test -Ddemo.pausa=true -Ddemo.pausa.ms=800

# Modo headless (configurado en serenity.conf → "headless.mode = true")
./gradlew test -Dheadless.mode=true
```

El reporte HTML queda en:
```
target/site/serenity/index.html
build/reports/tests/test/index.html
```

---

## Convenciones

### Screenplay
- **Tasks**: Acciones de negocio (Login, CreateRole, ...). Devuelven Task vía `Tasks.instrumented`.
- **Interactions**: Acciones atómicas de UI (`ClearAndType`, `WaitForMessage`, `Wait`).
- **Questions**: Preguntas sobre el estado (`TheMessage`, `TheRoleList`, ...).
- **UserInterfaces**: Locators estables usando `#id` o `[data-testid]`.

### Localizadores
El frontend expone **IDs estables** (`#login-email`, `#user-create`, ...) y
atributos `data-testid` en las filas (`[data-testid='role-row']`) para mantener
los selectores robustos.

### Datos únicos
`TestData` genera nombres y correos únicos con UUID y contador. Los nombres
explícitos de los escenarios conservan su prefijo y reciben un sufijo único.
El hook registra los nombres reservados por cada escenario y, al finalizar,
busca el ID exacto mediante la API autenticada del navegador. Elimina primero
templates, después categorías y finalmente roles. Solo elimina coincidencias
exactas de nombres generados en el escenario actual. El escenario negativo de
template reserva su nombre antes del intento, comprueba que no existía y verifica
por API que siga ausente; si aparece, falla y el hook elimina sus IDs aunque haya
fallado el escenario. Los datos de ejecuciones anteriores no se borran
automáticamente: podrían pertenecer a terceros.

Los escenarios negativos de registro comprueban un error de validación del
frontend y usan correo único cuando hay datos. Con el flujo actual no se envía
una solicitud de alta. La API de usuarios no permite eliminar cuentas (solo
desactivarlas); si una regresión llegara a crear una cuenta, no existe una
limpieza segura por API y habría que revisar ese registro aislado manualmente.
Los escenarios negativos de autenticación no crean entidades; un login fallido
puede modificar contadores de seguridad del usuario existente.

La aserción de creación requiere el mensaje específico de éxito y una fila con
el nombre esperado. La descripción del rol y el ID de categoría del template
se comprueban en la fila correspondiente. Un mensaje de error o de carga no
cumple esa aserción.

Gradle ejecuta el motor `junit-platform-suite`; los runners eligen sus features.
El filtro `--tests` de Gradle no limita los escenarios Cucumber anidados: en
esta suite ejecuta los cuatro módulos. `-Pmodule=...` aplica el tag del feature
como `cucumber.filter.tags` y selecciona únicamente los escenarios del módulo.
El reporte de un módulo puede mostrar los otros nueve escenarios como `SKIPPED`
por el filtro; la suite completa no excluye ninguno.
`--rerun-tasks` evita reutilizar resultados de la tarea `test`.

### Tiempos locales de referencia (30/11/2026)

Medidos como tiempo total del comando Gradle, con Chrome y servicios locales;
incluyen compilación y generación de reportes. Cada ejecución usó `clean` y
`--rerun-tasks`.

| Ejecución | Escenarios aprobados | Tiempo |
|-----------|----------------------|--------|
| Autenticación | 4/4 | 72,2 s |
| Registro | 2/2 | 56,0 s |
| Roles | 3/3 | 76,4 s |
| Catálogo | 4/4 | 87,2 s |
| Suite completa, pasada 1 | 13/13 | 200,4 s |
| Suite completa, pasada 2 | 13/13 | 202,5 s |

La suite completa tarda alrededor de 3 min 21 s en este entorno. El filtro
por módulo reduce el tiempo de respuesta para cambios localizados.

### Pausa demo
Para demos usar `-Ddemo.pausa=true -Ddemo.pausa.ms=800`.
En CI debe quedar en `false` (default).

---

## Troubleshooting

- **El driver no se descarga**: verifica tu conexión y la configuración de
  `webdriver.autodownload = true` en `serenity.conf`.
- **Timeouts frecuentes**: la API externa (Render) puede estar en "cold start";
  prueba a aumentar `webdriver.timeouts.pageload`.
- **Los features no se ejecutan**: confirma que el `Runner` apunte a
  `glue = com.zara.e2e.stepdefinitions` y al classpath `features`.

---

## Integración continua

En CI se recomienda ejecutar en headless:

```yaml
# ejemplo GitHub Actions
- name: Tests E2E
  run: ./gradlew clean test aggregate -Dheadless.mode=true
  env:
    APP_BASE_URL: http://localhost:8080
```
