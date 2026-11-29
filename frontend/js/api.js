// Cliente HTTP para la API de ZARA Supply Chain
(function (global) {
  'use strict';

  // Backend local vía docker compose (API_PORT=8081 en .env).
  // Cambia a 'https://supplychain-api-dzmc.onrender.com' para apuntar a producción.
  const API_BASE_URL = 'http://localhost:8081';
  const API_PREFIX = '/api/v1';
  const TOKEN_KEY = 'zara_token';

  function getToken() {
    try { return localStorage.getItem(TOKEN_KEY) || ''; } catch (_) { return ''; }
  }
  function setToken(t) {
    try { localStorage.setItem(TOKEN_KEY, t || ''); } catch (_) {}
  }
  function clearToken() {
    try { localStorage.removeItem(TOKEN_KEY); } catch (_) {}
  }

  async function request(path, { method = 'GET', body, auth = true, headers = {} } = {}) {
    const url = API_BASE_URL + path;
    const finalHeaders = {
      'Content-Type': 'application/json; charset=utf-8',
      Accept: 'application/json',
      ...headers,
    };
    if (auth) {
      const t = getToken();
      if (t) finalHeaders['Authorization'] = 'Bearer ' + t;
    }

    let response;
    try {
      response = await fetch(url, {
        method,
        headers: finalHeaders,
        body: body ? JSON.stringify(body) : undefined,
      });
    } catch (networkErr) {
      const err = new Error('No fue posible conectarse al servidor.');
      err.cause = networkErr;
      err.status = 0;
      throw err;
    }

    let data = null;
    const contentType = response.headers.get('Content-Type') || '';
    if (contentType.includes('application/json')) {
      try { data = await response.json(); } catch (_) { data = null; }
    } else {
      try { data = await response.text(); } catch (_) { data = null; }
    }

    if (!response.ok) {
      const message =
        (data && (data.mensaje || data.message || data.error || data.detail)) ||
        (typeof data === 'string' && data) ||
        'Error HTTP ' + response.status;
      const err = new Error(message);
      err.status = response.status;
      err.data = data;
      throw err;
    }

    return data;
  }

  const api = {
    BASE_URL: API_BASE_URL,
    PREFIX: API_PREFIX,
    getToken, setToken, clearToken,
    request,

    // Auth
    login: (email, password) =>
      request(API_PREFIX + '/auth/login', { method: 'POST', body: { email, password }, auth: false }),

    // Registro público (si el back lo expone sin auth; si no, lo hace un admin)
    register: (payload) =>
      request(API_PREFIX + '/usuarios', { method: 'POST', body: payload, auth: true }),

    // Usuarios
    listUsers: () => request(API_PREFIX + '/usuarios'),
    createUser: (payload) => request(API_PREFIX + '/usuarios', { method: 'POST', body: payload }),

    // Roles
    listRoles: () => request(API_PREFIX + '/roles'),
    createRole: (payload) => request(API_PREFIX + '/roles', { method: 'POST', body: payload }),
    deleteRole: (id) => request(API_PREFIX + '/roles/' + encodeURIComponent(id), { method: 'DELETE' }),

    // Categorías
    listCategories: () => request(API_PREFIX + '/categorias'),
    createCategory: (payload) => request(API_PREFIX + '/categorias', { method: 'POST', body: payload }),
    deleteCategory: (id) => request(API_PREFIX + '/categorias/' + encodeURIComponent(id), { method: 'DELETE' }),

    // Templates
    listTemplates: () => request(API_PREFIX + '/templates'),
    createTemplate: (payload) => request(API_PREFIX + '/templates', { method: 'POST', body: payload }),
    deleteTemplate: (id) => request(API_PREFIX + '/templates/' + encodeURIComponent(id), { method: 'DELETE' }),

    // Ventas
    listSales: () => request(API_PREFIX + '/ventas'),
    createSale: (payload) => request(API_PREFIX + '/ventas', { method: 'POST', body: payload }),
  };

  global.zaraApi = api;
})(window);
