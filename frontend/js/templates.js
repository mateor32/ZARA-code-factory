(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', async () => {
    if (!window.zaraCommon.initAppPage()) return;

    const form = document.getElementById('templates-form');
    const nameInput = document.getElementById('template-name');
    const categorySelect = document.getElementById('template-category');
    const descInput = document.getElementById('template-description');
    const createBtn = document.getElementById('template-create');
    const refreshBtn = document.getElementById('templates-refresh');
    const tbody = document.getElementById('templates-tbody');
    const msg = document.getElementById('templates-message');

    async function loadCategories() {
      try {
        const cats = window.zaraCommon.toArray(await window.zaraApi.listCategories());
        categorySelect.innerHTML = '<option value="">Selecciona una categoría</option>' +
          cats.map(c => `<option value="${window.zaraCommon.escapeHtml(c.id)}">${window.zaraCommon.escapeHtml(c.nombre || c.name)}</option>`).join('');
      } catch (_) {
        categorySelect.innerHTML = '<option value="">(no se pudieron cargar)</option>';
      }
    }

    async function loadTemplates({ silent = false } = {}) {
      if (!silent) window.zaraCommon.showMessage(msg, 'Cargando templates...', 'info');
      tbody.innerHTML = '<tr class="empty-row"><td colspan="5">Cargando...</td></tr>';
      try {
        const templates = window.zaraCommon.toArray(await window.zaraApi.listTemplates());
        if (templates.length === 0) {
          tbody.innerHTML = '<tr class="empty-row"><td colspan="5">Sin templates registrados</td></tr>';
        } else {
          tbody.innerHTML = templates.map(t => `
            <tr data-testid="template-row" data-id="${window.zaraCommon.escapeHtml(t.id)}">
              <td>${window.zaraCommon.escapeHtml(t.id)}</td>
              <td data-testid="template-cell-name">${window.zaraCommon.escapeHtml(t.nombre || t.name)}</td>
              <td>${window.zaraCommon.escapeHtml(t.categoriaId || '')}</td>
              <td>${window.zaraCommon.escapeHtml(t.temporada || '')}</td>
              <td>
                <button class="btn btn-danger" data-action="delete" data-testid="template-delete" data-id="${window.zaraCommon.escapeHtml(t.id)}">Eliminar</button>
              </td>
            </tr>`).join('');
        }
        if (!silent) window.zaraCommon.showMessage(msg, 'Templates cargados', 'success');
      } catch (err) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="5">Error al cargar</td></tr>';
        window.zaraCommon.showMessage(msg, err.message || 'Error al cargar templates', 'error');
      }
    }

    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const payload = {
        nombre: nameInput.value.trim(),
        categoriaId: categorySelect.value || undefined,
        temporada: descInput.value.trim() || undefined,
      };
      if (!payload.nombre) {
        window.zaraCommon.showMessage(msg, 'El nombre es obligatorio', 'error');
        return;
      }
      if (!payload.categoriaId) {
        window.zaraCommon.showMessage(msg, 'La categoría es obligatoria', 'error');
        return;
      }
      createBtn.disabled = true;
      try {
        await window.zaraApi.createTemplate(payload);
        form.reset();
        await loadTemplates({ silent: true });
        window.zaraCommon.showMessage(msg, 'Template creado correctamente', 'success');
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al crear template', 'error');
      } finally {
        createBtn.disabled = false;
      }
    });

    tbody.addEventListener('click', async (e) => {
      const btn = e.target.closest('button[data-action="delete"]');
      if (!btn) return;
      const id = btn.dataset.id;
      if (!id) return;
      if (!confirm('¿Eliminar este template?')) return;
      try {
        await window.zaraApi.deleteTemplate(id);
        await loadTemplates({ silent: true });
        window.zaraCommon.showMessage(msg, 'Template eliminado', 'success');
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al eliminar', 'error');
      }
    });

    refreshBtn.addEventListener('click', loadTemplates);

    await loadCategories();
    await loadTemplates();
  });
})();
