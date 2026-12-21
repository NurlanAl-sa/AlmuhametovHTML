document.addEventListener('click', function (event) {
  const button = event.target.closest('[data-password-toggle]');
  if (!button) return;
  const input = document.getElementById(button.dataset.passwordToggle);
  if (!input) return;
  const shouldShow = input.type === 'password';
  input.type = shouldShow ? 'text' : 'password';
  button.textContent = shouldShow ? 'Скрыть' : 'Показать';
  button.setAttribute('aria-label', shouldShow ? 'Скрыть пароль' : 'Показать пароль');
});
