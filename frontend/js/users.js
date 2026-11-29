(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', async () => {
    if (!window.zaraCommon.initAppPage()) return;

    const form = document.getElementById('users-form');
    const nameInput = document.getElementById('user-name');
    const emailInput = document.getElementById('user-email');
    const passwordInput = document.getElementById('user-password');
    const roleSelect = document.getElementById('user-role');
    const createBtn = document.getElementById('user-create');
    const refreshBtn = document.getElementById('users-refresh');
    const tbody = document.getElementById('users-tbody');
    const msg = document.getElementById('users-message');

    async function loadRoles() {
      try {
        const roles = window.zaraCommon.toArray(await window.zaraApi.listRoles());
        roleSelect.innerHTML = '<option value="">Selecciona un rol</option>' +
          roles.map(r => `<option value="${window.zaraCommon.escapeHtml(r.id ?? r.name)}">${window.zaraCommon.escapeHtml(r.name)}</option>`).join('');
      } catch (_) {
        roleSelect.innerHTML = '<option value="">(no se pudieron cargar roles)</option>';
      }
    }

    async function loadUsers() {
      window.zaraCommon.showMessage(msg, 'Cargando usuarios...', 'info');
      tbody.innerHTML = '<tr class="empty-row"><td colspan="5">Cargando...</td></tr>';
      try {
        const users = window.zaraCommon.toArray(await window.zaraApi.listUsers());
        if (users.length === 0) {
          tbody.innerHTML = '<tr class="empty-row"><td colspan="5">Sin usuarios registrados</td></tr>';
        } else {
          tbody.innerHTML = users.map(u => `
            <tr data-testid="user-row" data-id="${window.zaraCommon.escapeHtml(u.id)}">
              <td>${window.zaraCommon.escapeHtml(u.id)}</td>
              <td>${window.zaraCommon.escapeHtml(u.name)}</td>
              <td>${window.zaraCommon.escapeHtml(u.email)}</td>
              <td>${window.zaraCommon.escapeHtml((u.role && u.role.name) || u.roleName || '')}</td>
              <td>
                <button class="btn btn-danger" data-action="delete" data-testid="user-delete" data-id="${window.zaraCommon.escapeHtml(u.id)}">Eliminar</button>
              </td>
            </tr>`).join('');
        }
        window.zaraCommon.showMessage(msg, 'Usuarios cargados', 'success');
      } catch (err) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="5">Error al cargar</td></tr>';
        window.zaraCommon.showMessage(msg, err.message || 'Error al cargar usuarios', 'error');
      }
    }

    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const payload = {
        name: nameInput.value.trim(),
        email: emailInput.value.trim(),
        password: passwordInput.value,
        roleId: roleSelect.value || undefined,
      };
      if (!payload.name || !payload.email || !payload.password) {
        window.zaraCommon.showMessage(msg, 'Nombre, correo y contraseña son obligatorios', 'error');
        return;
      }
      createBtn.disabled = true;
      try {
        await window.zaraApi.createUser(payload);
        window.zaraCommon.showMessage(msg, 'Usuario creado correctamente', 'success');
        form.reset();
        await loadUsers();
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al crear usuario', 'error');
      } finally {
        createBtn.disabled = false;
      }
    });

    tbody.addEventListener('click', async (e) => {
      const btn = e.target.closest('button[data-action="delete"]');
      if (!btn) return;
      const id = btn.dataset.id;
      if (!id) return;
      if (!confirm('¿Eliminar este usuario?')) return;
      try {
        await window.zaraApi.deleteUser(id);
        window.zaraCommon.showMessage(msg, 'Usuario eliminado', 'success');
        await loadUsers();
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al eliminar', 'error');
      }
    });

    refreshBtn.addEventListener('click', loadUsers);

    await loadRoles();
    await loadUsers();
  });
})();
