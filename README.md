<p align="center"><img src="www/icon-logo.png" alt="Vydin" width="88"></p>

<h1 align="center">Vydin</h1>
<p align="center">A lightweight chat app for Android and the web.</p>
<p align="center"><a href="README.zh-CN.md">简体中文</a> · <a href="https://github.com/Vydin-Group/Vydin/releases">Releases</a> · <a href="BUILD.md">Build guide</a></p>

Bring your own API key, pick a model and start a conversation. You can keep one model for writing and choose another for search. Chats and settings are stored on your device.

## Get started

1. **Android** — Download the APK attached to a [stable release](https://github.com/Vydin-Group/Vydin/releases) when available. **Web** — Serve the contents of `www/` over HTTPS. For a local preview, run `python -m http.server 8000 --directory www` and visit [localhost](http://localhost:8000).
2. Open Settings, add a provider and enter your API key. Choose a model from that provider.
3. Start a chat. For a longer project, group related chats together and keep notes in memory.

## Inside Vydin

- Switch between providers including OpenRouter, Gemini, Vercel AI Gateway and DeepInfra.
- Search past conversations, archive chats and export backups in JSON or Markdown.
- Review token usage, including cached tokens when reported by the provider.
- Switch between English and Simplified Chinese, and choose a light or dark theme.

## Data and updates

The browser and Android app have separate local stores. Back up your chats before clearing site data or uninstalling. Keep API keys out of shared backups. Your selected model and search services receive the data needed for their requests and may charge for usage.

On startup, Vydin checks GitHub for stable releases at most once every 72 hours after a successful check. Turn off automatic checks in General or check manually in About Vydin. Android updates require installation confirmation.

## Credits

Product and design by Nine. Development with Gemini. Release engineering and documentation with Sullivan (ChatGPT).
