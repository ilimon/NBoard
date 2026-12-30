const root = document.documentElement;

// Theme toggle (dark default)
const themeToggle = document.getElementById('theme-toggle');
function setTheme(mode) {
  if (mode === 'light') {
    root.setAttribute('data-theme', 'light');
    try { localStorage.setItem('nboard-theme-mode', 'light'); } catch (e) {}
  } else {
    root.removeAttribute('data-theme');
    try { localStorage.setItem('nboard-theme-mode', 'dark'); } catch (e) {}
  }
}
try {
  const saved = localStorage.getItem('nboard-theme-mode');
  if (saved === 'light') setTheme('light');
} catch (e) {}
if (themeToggle) {
  themeToggle.addEventListener('click', () => {
    const light = root.getAttribute('data-theme') === 'light';
    setTheme(light ? 'dark' : 'light');
  });
}

// Nav scroll progress
const topnav = document.getElementById('topnav');
function updateNav() {
  const y = window.scrollY || 0;
  const p = Math.min(1, Math.max(0, y / 140));
  if (topnav) {
    topnav.style.setProperty('--nav-p', p);
    if (y > 8) topnav.classList.add('solid'); else topnav.classList.remove('solid');
  }
}
window.addEventListener('scroll', updateNav, { passive: true });
updateNav();

// Press bounce
document.addEventListener('pointerdown', (e) => {
  const t = e.target.closest && e.target.closest('.press');
  if (t) t.classList.add('down');
});
document.addEventListener('pointerup', () => {
  document.querySelectorAll('.press.down').forEach((el) => el.classList.remove('down'));
});
document.addEventListener('pointercancel', () => {
  document.querySelectorAll('.press.down').forEach((el) => el.classList.remove('down'));
});

// Reveal on scroll
const reveals = document.querySelectorAll('.reveal');
if ('IntersectionObserver' in window) {
  const io = new IntersectionObserver((entries) => {
    entries.forEach((entry) => {
      if (entry.isIntersecting) {
        entry.target.classList.add('is-visible');
        io.unobserve(entry.target);
      }
    });
  }, { threshold: 0.12 });
  reveals.forEach((el) => io.observe(el));
} else {
  reveals.forEach((el) => el.classList.add('is-visible'));
}

// Copy buttons
document.querySelectorAll('.copy-btn').forEach((btn) => {
  btn.addEventListener('click', async () => {
    const text = btn.dataset.copy || '';
    try {
      await navigator.clipboard.writeText(text);
      const old = btn.textContent;
      btn.textContent = 'Copied';
      setTimeout(() => { btn.textContent = old; }, 1500);
    } catch (e) {
      btn.textContent = 'Copy failed';
      setTimeout(() => { btn.textContent = 'Copy'; }, 1500);
    }
  });
});

// Download chooser
const archInputs = document.querySelectorAll('input[name="arch"]');
const editionInputs = document.querySelectorAll('input[name="edition"]');
const downloadLink = document.getElementById('download-link');
function updateDownload() {
  const arch = document.querySelector('input[name="arch"]:checked')?.value || 'arm64';
  const edition = document.querySelector('input[name="edition"]:checked')?.value || 'full';
  const label = `Download ${edition === 'full' ? 'Full' : 'Lite'} (${arch === 'arm64' ? 'arm64-v8a' : 'armeabi-v7a'})`;
  if (downloadLink) downloadLink.textContent = label;
}
archInputs.forEach((i) => i.addEventListener('change', updateDownload));
editionInputs.forEach((i) => i.addEventListener('change', updateDownload));
updateDownload();

// Tour tabs
const tourButtons = document.querySelectorAll('.navbar button[data-tab]');
const tourPanes = document.querySelectorAll('.tour-pane');
const tourCaption = document.getElementById('tour-caption');
const captions = {
  type: 'Type in Bangla, English, or both.',
  themes: '49 themes, one studio. Every theme is a JSON file you own.',
  clipboard: 'OTPs and card numbers are not stored or suggested.',
  privacy: 'No telemetry. No account. No cloud by default.'
};
const hl = document.getElementById('tour-hl');
function setTab(tab) {
  tourButtons.forEach((b) => {
    const on = b.dataset.tab === tab;
    b.classList.toggle('on', on);
    b.setAttribute('aria-selected', String(on));
  });
  tourPanes.forEach((p) => p.classList.toggle('on', p.dataset.pane === tab));
  if (tourCaption) tourCaption.textContent = captions[tab] || '';
  const idx = [...tourButtons].findIndex((b) => b.dataset.tab === tab);
  if (hl && idx >= 0) hl.style.left = (10 + idx * 64) + 'px';
}
tourButtons.forEach((b) => b.addEventListener('click', () => setTab(b.dataset.tab)));
setTab('type');

// Horizontal scroller drag
function enableDrag(scroller) {
  if (!scroller) return;
  let isDown = false, startX = 0, scrollLeft = 0;
  scroller.addEventListener('pointerdown', (e) => {
    isDown = true;
    scroller.classList.add('dragging');
    startX = e.pageX - scroller.offsetLeft;
    scrollLeft = scroller.scrollLeft;
  });
  scroller.addEventListener('pointerleave', () => { isDown = false; scroller.classList.remove('dragging'); });
  scroller.addEventListener('pointerup', () => { isDown = false; scroller.classList.remove('dragging'); });
  scroller.addEventListener('pointermove', (e) => {
    if (!isDown) return;
    e.preventDefault();
    const x = e.pageX - scroller.offsetLeft;
    scroller.scrollLeft = scrollLeft - (x - startX);
  });
}
enableDrag(document.getElementById('mod-scroller'));
enableDrag(document.getElementById('theme-scroller'));
enableDrag(document.getElementById('devices-track')?.parentElement);

