// Utilidades comunes para las páginas internas
(function (global) {
  'use strict';

  function showMessage(el, text, type) {
    if (!el) return;
    el.textContent = text || '';
    el.classList.remove('success', 'error', 'info');
    if (type) el.classList.add(type);
    if (text) el.classList.add('visible'); else el.classList.remove('visible');
  }

  function clearMessage(el) {
    if (!el) return;
    el.textContent = '';
    el.classList.remove('success', 'error', 'info', 'visible');
  }

  function escapeHtml(text) {
    return String(text == null ? '' : text)
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#039;');
  }

  function renderUserInHeader() {
    const user = global.zaraAuth && global.zaraAuth.getUser();
    const el = document.getElementById('current-user');
    if (el && user) {
      el.textContent = user.name || user.email || 'Usuario';
    }
  }

  function wireLogout() {
    const btn = document.getElementById('logout-button');
    if (!btn || !global.zaraAuth) return;
    btn.addEventListener('click', (e) => {
      e.preventDefault();
      global.zaraAuth.logout();
    });
  }

  function initAppPage() {
    if (!global.zaraAuth || !global.zaraAuth.requireAuth()) return false;
    renderUserInHeader();
    wireLogout();
    return true;
  }

  function formatDate(value) {
    if (!value) return '';
    try {
      const d = new Date(value);
      if (isNaN(d.getTime())) return String(value);
      return d.toLocaleString('es-CO');
    } catch (_) { return String(value); }
  }

  function toArray(data) {
    if (Array.isArray(data)) return data;
    if (data && Array.isArray(data.content)) return data.content;
    if (data && Array.isArray(data.items)) return data.items;
    if (data && Array.isArray(data.data)) return data.data;
    return [];
  }

  global.zaraCommon = {
    showMessage, clearMessage, escapeHtml,
    renderUserInHeader, wireLogout, initAppPage,
    formatDate, toArray,
  };
})(window);
