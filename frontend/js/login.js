(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', () => {
    // Si ya está autenticado, ir al dashboard
    if (window.zaraAuth && window.zaraAuth.isAuthenticated()) {
      window.location.href = 'pages/dashboard.html';
      return;
    }

    const form = document.getElementById('login-form');
    const emailInput = document.getElementById('login-email');
    const passwordInput = document.getElementById('login-password');
    const submitBtn = document.getElementById('login-submit');
    const msg = document.getElementById('login-message');

    form.addEventListener('submit', async (e) => {
      e.preventDefault();

      const email = emailInput.value.trim();
      const password = passwordInput.value;

      msg.textContent = '';
      msg.classList.remove('success', 'error', 'info', 'visible');

      if (!email || !password) {
        msg.textContent = 'Debes completar correo y contraseña';
        msg.classList.add('error', 'visible');
        return;
      }

      submitBtn.disabled = true;
      submitBtn.textContent = 'Ingresando...';

      try {
        const response = await window.zaraApi.login(email, password);

        const token = response && (response.accessToken || response.token || response.jwt);
        if (!token) {
          if (response && response.mfaRequerido) {
            throw new Error('Este usuario requiere MFA (no soportado en este frontend)');
          }
          throw new Error('No se recibió un token válido');
        }

        window.zaraApi.setToken(token);
        const user = response.usuario || response.user || { email };
        window.zaraAuth.saveUser(user);

        msg.textContent = 'Inicio de sesión exitoso';
        msg.classList.add('success', 'visible');

        setTimeout(() => { window.location.href = 'pages/dashboard.html'; }, 400);
      } catch (err) {
        msg.textContent = err.message || 'Credenciales inválidas';
        msg.classList.add('error', 'visible');
      } finally {
        submitBtn.disabled = false;
        submitBtn.textContent = 'Ingresar';
      }
    });
  });
})();
