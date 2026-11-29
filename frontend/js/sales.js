(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', async () => {
    if (!window.zaraCommon.initAppPage()) return;

    const form = document.getElementById('sales-form');
    const templateSelect = document.getElementById('sale-template');
    const qtyInput = document.getElementById('sale-quantity');
    const priceInput = document.getElementById('sale-price');
    const createBtn = document.getElementById('sale-create');
    const refreshBtn = document.getElementById('sales-refresh');
    const tbody = document.getElementById('sales-tbody');
    const msg = document.getElementById('sales-message');

    async function loadTemplates() {
      try {
        const templates = window.zaraCommon.toArray(await window.zaraApi.listTemplates());
        templateSelect.innerHTML = '<option value="">Selecciona un template</option>' +
          templates.map(t => `<option value="${window.zaraCommon.escapeHtml(t.id)}">${window.zaraCommon.escapeHtml(t.name)}</option>`).join('');
      } catch (_) {
        templateSelect.innerHTML = '<option value="">(no se pudieron cargar)</option>';
      }
    }

    async function loadSales() {
      window.zaraCommon.showMessage(msg, 'Cargando ventas...', 'info');
      tbody.innerHTML = '<tr class="empty-row"><td colspan="6">Cargando...</td></tr>';
      try {
        const sales = window.zaraCommon.toArray(await window.zaraApi.listSales());
        if (sales.length === 0) {
          tbody.innerHTML = '<tr class="empty-row"><td colspan="6">Sin ventas registradas</td></tr>';
        } else {
          tbody.innerHTML = sales.map(s => {
            const qty = Number(s.quantity || 0);
            const price = Number(s.unitPrice || s.price || 0);
            const total = Number(s.total ?? qty * price);
            return `
              <tr data-testid="sale-row" data-id="${window.zaraCommon.escapeHtml(s.id)}">
                <td>${window.zaraCommon.escapeHtml(s.id)}</td>
                <td>${window.zaraCommon.escapeHtml((s.template && s.template.name) || s.templateName || '')}</td>
                <td>${qty}</td>
                <td>${price.toFixed(2)}</td>
                <td>${total.toFixed(2)}</td>
                <td>${window.zaraCommon.escapeHtml(window.zaraCommon.formatDate(s.createdAt || s.date))}</td>
              </tr>`;
          }).join('');
        }
        window.zaraCommon.showMessage(msg, 'Ventas cargadas', 'success');
      } catch (err) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="6">Error al cargar</td></tr>';
        window.zaraCommon.showMessage(msg, err.message || 'Error al cargar ventas', 'error');
      }
    }

    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      const payload = {
        templateId: templateSelect.value || undefined,
        quantity: Number(qtyInput.value) || 0,
        unitPrice: Number(priceInput.value) || 0,
      };
      if (!payload.templateId) {
        window.zaraCommon.showMessage(msg, 'Debes seleccionar un template', 'error');
        return;
      }
      if (payload.quantity <= 0 || payload.unitPrice < 0) {
        window.zaraCommon.showMessage(msg, 'Cantidad y precio deben ser válidos', 'error');
        return;
      }
      createBtn.disabled = true;
      try {
        await window.zaraApi.createSale(payload);
        window.zaraCommon.showMessage(msg, 'Venta registrada correctamente', 'success');
        form.reset();
        qtyInput.value = '1';
        await loadSales();
      } catch (err) {
        window.zaraCommon.showMessage(msg, err.message || 'Error al registrar venta', 'error');
      } finally {
        createBtn.disabled = false;
      }
    });

    refreshBtn.addEventListener('click', loadSales);

    await loadTemplates();
    await loadSales();
  });
})();
