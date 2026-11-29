# ZARA Supply Chain - Pruebas E2E (Serenity BDD + Screenplay + Cucumber)

Proyecto de automatización end-to-end del frontend de **ZARA Supply Chain**, construido con **Serenity BDD**, el patrón **Screenplay** y **Cucumber + Gherkin en español**.

El frontend bajo prueba (ubicado en `../frontend`) consume la API pública
`https://supplychain-api-dzmc.onrender.com`.

---

## Stack

| Componente       | Versión  |
|------------------|----------|
| Java             | 17       |
| Gradle           | 8.x      |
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
        │   ├── runners/Runner.java            (CucumberWithSerenity)
        │   └── stepdefinitions/
        │       ├── Hooks.java                 (@Before: OnlineCast + actor)
        │       ├── AuthStepDefinitions.java
        │       ├── RegisterStepDefinitions.java
        │       ├── RoleStepDefinitions.java
        │       └── CatalogStepDefinitions.java
        └── resources/features/
            ├── autenticacion.feature
            ├── registro.feature
            ├── roles.feature
            └── catalogo.feature
```

---

## Requisitos previos

- JDK 17+
- Gradle (o usar el wrapper del proyecto raíz si se agrega)
- Google Chrome instalado (el driver se descarga automáticamente)
- Un servidor local sirviendo `../frontend` en el puerto 8080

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

## Ejecución de pruebas

```bash
# Todos los features
./gradlew clean test aggregate

# Filtrando por tags
./gradlew test -Dcucumber.filter.tags="@autenticacion"
./gradlew test -Dcucumber.filter.tags="@roles and not @eliminar"

# Con pausa demo (útil para presentaciones)
./gradlew test -Ddemo.pausa=true -Ddemo.pausa.ms=800

# Modo headless (configurado en serenity.conf → "headless.mode = true")
./gradlew test -Dheadless.mode=true
```

El reporte HTML queda en:
```
build/reports/serenity/index.html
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
`TestData` genera nombres y correos únicos combinando `System.currentTimeMillis()`
con un `AtomicInteger`, para que las ejecuciones en paralelo o repetidas no
colisionen.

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
