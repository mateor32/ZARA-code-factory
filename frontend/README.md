# ZARA Supply Chain - Frontend

Frontend funcional en **HTML + CSS + JavaScript vanilla** que consume la API:
```
https://supplychain-api-dzmc.onrender.com
```

## Estructura

```
frontend/
├── index.html              Login
├── pages/
│   ├── register.html
│   ├── dashboard.html
│   ├── users.html
│   ├── roles.html
│   ├── categories.html
│   ├── templates.html
│   └── sales.html
├── css/styles.css
└── js/
    ├── api.js       Cliente HTTP
    ├── auth.js      Sesión / token / redirecciones
    ├── common.js    Helpers UI (mensajes, tabla, usuario actual, logout)
    ├── login.js
    ├── register.js
    ├── dashboard.js
    ├── users.js
    ├── roles.js
    ├── categories.js
    ├── templates.js
    └── sales.js
```

## Cómo servirlo

Al ser estático, basta con cualquier servidor HTTP:

```bash
# Python
python -m http.server 8080

# Node
npx serve -l 8080 .
```

Y abrir http://localhost:8080.

## Localizadores para pruebas E2E

Todos los elementos interactivos exponen:
- Un `id` estable (`#login-submit`, `#role-create`, ...).
- Las filas de las tablas exponen `data-testid` (`user-row`, `role-row`, ...).

Con esto los selectores en Serenity Screenplay se mantienen simples y robustos.
