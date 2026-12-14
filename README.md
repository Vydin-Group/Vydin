<p align="center"><img src="www/icon-logo.png" width="72" alt="Vydin"></p>

<h1 align="center">Vydin</h1>

<p align="center">A lightweight chat app for Android and the web.</p>
<p align="center"><a href="README.zh-CN.md">简体中文</a> · <a href="https://github.com/Vydin-Group/Vydin/releases">Releases</a> · <a href="https://github.com/Vydin-Group/Vydin/blob/main/BUILD.md">Build guide</a></p>

Bring your own API key and choose a model. Start a chat with Vydin, the built-in persona, or give your own assistant a name, a voice and a set of preferences.

Swipe up on the empty home screen for Vydin or down for Custom. You can also tap either name.

<p align="center"><img src="docs/screenshots/chat.webp" width="31%" alt="Persona picker and reasoning controls"> <img src="docs/screenshots/swipe.gif" width="31%" alt="Swipe up for Vydin and down for Custom"> <img src="docs/screenshots/update.webp" width="31%" alt="Review release notes before updating"></p>

## Meet Vydin

Vydin replies in your language. In English, he tends to type in lowercase, keep things brief and deliver a joke with a straight face. When the conversation turns serious, he drops the jokes.

Ask him why he made up a birthplace and he has a practical answer. Telling people he’s made of tokens gets old. A village that doesn’t exist makes a better story.

<p align="center"><img src="docs/screenshots/origin.webp" width="460" alt="Vydin explains why he invented a hometown"></p>

## Everyday use

- **Choose models by task.** Use your main model for replies and a secondary model for search and summaries as needed. Providers include OpenRouter, Gemini, Vercel AI Gateway and DeepInfra.
- **Organize long conversations.** Save recurring details as memories or turn a conversation into a titled, tagged archive entry. Each writing project can keep its own chats, memories and archives.
- **See what goes into a reply.** Compare cumulative API usage with the estimated context for the next turn. See how much of that context comes from instructions, memory and chat history.
- **Adjust the interface.** Switch between English and Simplified Chinese, or between light and dark themes. Bubble mode splits replies at line breaks and hides the reasoning panel.

<p align="center"><img src="docs/screenshots/models.webp" width="36%" alt="Main and secondary model selection"> <img src="docs/screenshots/stats.webp" width="36%" alt="Token usage and context breakdown"></p>

<details>
<summary>View theme and language settings</summary>

<p align="center"><img src="docs/screenshots/settings.webp" width="42%" alt="Settings in dark mode"> <img src="docs/screenshots/appearance.webp" width="42%" alt="Light theme, message layout and language"></p>

</details>

## Get started

1. **Android** — Download the APK from [Releases](https://github.com/Vydin-Group/Vydin/releases). **Web** — Serve the contents of `www/` over HTTPS.
2. Open **Settings → API Keys**, add your provider and key, then select a main model in **Model Settings**.
3. Start a new chat, choose Vydin or your own assistant and send a message.

Chats and settings stay in separate local stores on Android and in your browser. Export a backup before clearing data or switching devices. Leave API keys out of shared backups. Your chosen model and search providers receive the data needed for each request and may charge for usage.

Vydin checks GitHub for stable releases at startup when at least 72 hours have passed since the last successful check. Disable automatic checks in General Settings or check manually in About Vydin.

## Credits

Product design · **Willow-Vydin group**  
Development assistance · Gemini  
Build and documentation assistance · ChatGPT
