// Helpers de sesión / autenticación en el frontend
(function (global) {
  'use strict';

  const USER_KEY = 'zara_user';

  function saveUser(user) {
    try { localStorage.setItem(USER_KEY, JSON.stringify(user || {})); } catch (_) {}
  }
  function getUser() {
    try {
      const raw = localStorage.getItem(USER_KEY);
      return raw ? JSON.parse(raw) : null;
    } catch (_) { return null; }
  }
  function clearUser() {
    try { localStorage.removeItem(USER_KEY); } catch (_) {}
  }

  function isAuthenticated() {
    return !!(global.zaraApi && global.zaraApi.getToken());
  }

  function redirectToLogin() {
    const path = window.location.pathname;
    if (path.includes('/pages/')) {
      window.location.href = '../index.html';
    } else {
      window.location.href = 'index.html';
    }
  }

  function requireAuth() {
    if (!isAuthenticated()) {
      redirectToLogin();
      return false;
    }
    return true;
  }

  function logout() {
    if (global.zaraApi) global.zaraApi.clearToken();
    clearUser();
    redirectToLogin();
  }

  global.zaraAuth = {
    saveUser, getUser, clearUser,
    isAuthenticated, requireAuth, logout, redirectToLogin,
  };
})(window);
