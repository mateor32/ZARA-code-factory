(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('register-form');
    const nameInput = document.getElementById('register-name');
    const emailInput = document.getElementById('register-email');
    const passwordInput = document.getElementById('register-password');
    const confirmInput = document.getElementById('register-password-confirm');
    const submitBtn = document.getElementById('register-submit');
    const msg = document.getElementById('register-message');

    form.addEventListener('submit', async (e) => {
      e.preventDefault();

      const name = nameInput.value.trim();
      const email = emailInput.value.trim();
      const password = passwordInput.value;
      const confirm = confirmInput.value;

      msg.textContent = '';
      msg.classList.remove('success', 'error', 'info', 'visible');

      if (!name || !email || !password) {
        msg.textContent = 'Todos los campos son obligatorios';
        msg.classList.add('error', 'visible');
        return;
      }
      if (password !== confirm) {
        msg.textContent = 'Las contraseñas no coinciden';
        msg.classList.add('error', 'visible');
        return;
      }
      if (password.length < 12) {
        msg.textContent = 'La contraseña debe tener al menos 12 caracteres';
        msg.classList.add('error', 'visible');
        return;
      }

      submitBtn.disabled = true;
      submitBtn.textContent = 'Creando cuenta...';

      try {
        await window.zaraApi.register({ nombreCompleto: name, email, password });
        msg.textContent = 'Usuario registrado correctamente. Ya puedes iniciar sesión.';
        msg.classList.remove('error');
        msg.classList.add('success', 'visible');
        form.reset();
      } catch (err) {
        msg.textContent = err.message || 'No fue posible registrar el usuario';
        msg.classList.add('error', 'visible');
      } finally {
        submitBtn.disabled = false;
        submitBtn.textContent = 'Registrarme';
      }
    });
  });
})();
