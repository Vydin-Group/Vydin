const CACHE_NAME = 'vydin-pwa-v63';
const CORE_ASSETS = [
  './',
  './index.html',
  './manifest.json',
  './icon-192.png',
  './icon-512.png',
  './icon-logo.png',
  './fonts/Newsreader-Variable.woff2',
  './fonts/Newsreader-Italic-Variable.woff2',
  './fonts/Onest-Variable.woff2',
  './fonts/SourceHanSerifSC-SemiBold.woff2',
  './fonts/LXGWWenKaiGB-Regular.woff2',
  './fonts/OFL.txt',
];

self.addEventListener('install', (event) => {
  self.skipWaiting();
  event.waitUntil(
    caches.open(CACHE_NAME).then((cache) => cache.addAll(CORE_ASSETS)).catch(() => {})
  );
});

self.addEventListener('activate', (event) => {
  event.waitUntil(
    caches.keys().then((keys) =>
      Promise.all(keys.filter((k) => k.startsWith('vydin-pwa-') && k !== CACHE_NAME).map((k) => caches.delete(k)))
    ).then(() => self.clients.claim())
  );
});

self.addEventListener('fetch', (event) => {
  const req = event.request;
  if (req.method !== 'GET' || req.cache === 'no-store') return;
  const url = new URL(req.url);
  if (url.origin !== self.location.origin) return;

  // Serve static icons and local fonts cache-first for instant offline rendering
  if (url.pathname.endsWith('.png') || url.pathname.endsWith('.woff2') || url.pathname.endsWith('/OFL.txt')) {
    event.respondWith(
      caches.match(req).then((cached) => {
        if (cached) return cached;
        return fetch(req).then((res) => {
          if (res && res.status === 200) {
            const copy = res.clone();
            caches.open(CACHE_NAME).then((cache) => cache.put(req, copy)).catch(() => {});
          }
          return res;
        });
      })
    );
    return;
  }

  const networkReq =
    req.mode === 'navigate' || url.pathname.endsWith('.html') || url.pathname === '/'
      ? new Request(req, { cache: 'no-cache' })
      : req;

  event.respondWith(
    fetch(networkReq)
      .then((res) => {
        if (res && res.status === 200) {
          const copy = res.clone();
          caches.open(CACHE_NAME).then((cache) => cache.put(req, copy)).catch(() => {});
        }
        return res;
      })
      .catch(() => caches.match(req))
  );
});

self.addEventListener('message', (event) => {
  if (event.data === 'SKIP_WAITING') self.skipWaiting();
});