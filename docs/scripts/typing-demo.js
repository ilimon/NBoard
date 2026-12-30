const input = document.getElementById('demo-input');
const output = document.getElementById('demo-output');

const map = {
  ami: 'আমি',
  bangla: 'বাংলা',
  banglay: 'বাংলায়',
  lekhi: 'লেখি',
  tomake: 'তোমাকে',
  bhalobashi: 'ভালোবাসি',
  dhonnobad: 'ধন্যবাদ',
  kemon: 'কেমন',
  acho: 'আছো',
  shobai: 'সবাই',
  kire: 'কিরে',
  valo: 'ভালো',
  bhalo: 'ভালো'
};

function convert(text) {
  return text
    .split(/(\s+)/)
    .map((part) => (map[part.trim().toLowerCase()] ? map[part.trim().toLowerCase()] : part))
    .join('');
}

if (input && output) {
  input.addEventListener('input', () => {
    const value = input.value;
    output.textContent = value.trim() === '' ? 'আমি বাংলায় লেখি' : convert(value);
  });
}
