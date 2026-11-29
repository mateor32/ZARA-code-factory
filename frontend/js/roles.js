(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', async () => {
    if (!window.zaraCommon.initAppPage()) return;

    const form = document.getElementById('roles-form');
    const nameInput = document.getElementById('role-name');
    const descInput = document.getElementById('role-description');
    const createBtn = document.getElementById('role-create');
    const refreshBtn = document.getElementById('roles-refresh');
    const tbody = document.getElementById('roles-tbody');
    const msg = document.getElementById('roles-message');

    async function loadRoles({ silent = false } = {}) {
      if (!silent) window.zaraCommon.showMessage(msg, 'Cargando roles...', 'info');
      tbody.innerHTML = '<tr class="empty-row"><td colspan="4">Cargando...</td></tr>';
      try {
        const roles = window.zaraCommon.toArray(await window.zaraApi.listRoles());
        if (roles.length === 0) {
          tbody.innerHTML = '<tr class="empty-row"><td colspan="4">Sin roles registrados</td></tr>';
        } else {
          tbody.innerHTML = roles.map(r => `
            <tr data-testid="role-row" data-id="${window.zaraCommon.escapeHtml(r.id)}">
              <td>${window.zaraCommon.escapeHtml(r.id)}</td>
              <td data-testid="role-cell-name">${window.zaraCommon.escapeHtml(r.nombre || r.name)}</td>
              <td>${window.zaraCommon.escapeHtml(r.descripcion || r.description || '')}</td>
              <td>
                <button class="btn btn-danger" data-action="delete" data-testid="role-delete" data-id="${window.zaraCommon.escapeHtml(r.id)}">Eliminar</button>
              </td>
            </tr>`).join('');
        }
        if (!silent) window.zaraCommon.showMessage(msg, 'Roles cargados', 'success');
      } catch (err) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="4">Error al cargar</td></tr>';
        window.zaraCommon.showMessage(msg, err.message || 'Error al cargar roles', 'error');
      }
    }

    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const payload = { nombre: nameInput.value.trim(), descripcion: descInput.value.trim() };
      if (!payload.nombre) {
        window.zaraCommon.showMessage(msg, 'El nombre del rol es obligatorio', 'error');
        return;
      }
      createBtn.disabled = true;
      try {
        await window.zaraApi.createRole(payload);
        form.reset();
        await loadRoles({ silent: true });
        window.zaraCommon.showMessage(msg, 'Rol creado correctamente', 'success');
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al crear rol', 'error');
      } finally {
        createBtn.disabled = false;
      }
    });

    tbody.addEventListener('click', async (e) => {
      const btn = e.target.closest('button[data-action="delete"]');
      if (!btn) return;
      const id = btn.dataset.id;
      if (!id) return;
      if (!confirm('¿Eliminar este rol?')) return;
      try {
        await window.zaraApi.deleteRole(id);
        await loadRoles({ silent: true });
        window.zaraCommon.showMessage(msg, 'Rol eliminado', 'success');
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al eliminar', 'error');
      }
    });

    refreshBtn.addEventListener('click', loadRoles);

    await loadRoles();
  });
})();
