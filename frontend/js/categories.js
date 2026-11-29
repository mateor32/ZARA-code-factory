(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', async () => {
    if (!window.zaraCommon.initAppPage()) return;

    const form = document.getElementById('categories-form');
    const nameInput = document.getElementById('category-name');
    const descInput = document.getElementById('category-description');
    const createBtn = document.getElementById('category-create');
    const refreshBtn = document.getElementById('categories-refresh');
    const tbody = document.getElementById('categories-tbody');
    const msg = document.getElementById('categories-message');

    async function loadCategories({ silent = false } = {}) {
      if (!silent) window.zaraCommon.showMessage(msg, 'Cargando categorías...', 'info');
      tbody.innerHTML = '<tr class="empty-row"><td colspan="4">Cargando...</td></tr>';
      try {
        const cats = window.zaraCommon.toArray(await window.zaraApi.listCategories());
        if (cats.length === 0) {
          tbody.innerHTML = '<tr class="empty-row"><td colspan="4">Sin categorías registradas</td></tr>';
        } else {
          tbody.innerHTML = cats.map(c => `
            <tr data-testid="category-row" data-id="${window.zaraCommon.escapeHtml(c.id)}">
              <td>${window.zaraCommon.escapeHtml(c.id)}</td>
              <td data-testid="category-cell-name">${window.zaraCommon.escapeHtml(c.nombre || c.name)}</td>
              <td>${window.zaraCommon.escapeHtml(c.descripcion || c.description || '')}</td>
              <td>
                <button class="btn btn-danger" data-action="delete" data-testid="category-delete" data-id="${window.zaraCommon.escapeHtml(c.id)}">Eliminar</button>
              </td>
            </tr>`).join('');
        }
        if (!silent) window.zaraCommon.showMessage(msg, 'Categorías cargadas', 'success');
      } catch (err) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="4">Error al cargar</td></tr>';
        window.zaraCommon.showMessage(msg, err.message || 'Error al cargar categorías', 'error');
      }
    }

    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const payload = { nombre: nameInput.value.trim() };
      if (!payload.nombre) {
        window.zaraCommon.showMessage(msg, 'El nombre es obligatorio', 'error');
        return;
      }
      createBtn.disabled = true;
      try {
        await window.zaraApi.createCategory(payload);
        form.reset();
        await loadCategories({ silent: true });
        window.zaraCommon.showMessage(msg, 'Categoría creada correctamente', 'success');
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al crear categoría', 'error');
      } finally {
        createBtn.disabled = false;
      }
    });

    tbody.addEventListener('click', async (e) => {
      const btn = e.target.closest('button[data-action="delete"]');
      if (!btn) return;
      const id = btn.dataset.id;
      if (!id) return;
      if (!confirm('¿Eliminar esta categoría?')) return;
      try {
        await window.zaraApi.deleteCategory(id);
        await loadCategories({ silent: true });
        window.zaraCommon.showMessage(msg, 'Categoría eliminada', 'success');
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al eliminar', 'error');
      }
    });

    refreshBtn.addEventListener('click', loadCategories);

    await loadCategories();
  });
})();
