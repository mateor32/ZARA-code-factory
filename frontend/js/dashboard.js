(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', async () => {
    if (!window.zaraCommon.initAppPage()) return;

    const msg = document.getElementById('dashboard-message');
    const usersEl = document.getElementById('stat-users-count');
    const rolesEl = document.getElementById('stat-roles-count');
    const categoriesEl = document.getElementById('stat-categories-count');
    const templatesEl = document.getElementById('stat-templates-count');

    window.zaraCommon.showMessage(msg, 'Cargando estadísticas...', 'info');

    async function safeCount(fn) {
      try {
        const data = await fn();
        return window.zaraCommon.toArray(data).length;
      } catch (_) {
        return '--';
      }
    }

    const [users, roles, categories, templates] = await Promise.all([
      safeCount(window.zaraApi.listUsers),
      safeCount(window.zaraApi.listRoles),
      safeCount(window.zaraApi.listCategories),
      safeCount(window.zaraApi.listTemplates),
    ]);

    usersEl.textContent = users;
    rolesEl.textContent = roles;
    categoriesEl.textContent = categories;
    templatesEl.textContent = templates;

    window.zaraCommon.showMessage(msg, 'Datos actualizados', 'success');
  });
})();
