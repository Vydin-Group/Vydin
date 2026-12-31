# Release Notes

> Each version section starts with `## vX.Y.Z`. When publishing a release, GitHub Actions automatically extracts the matching section from this file for the GitHub Release notes.

## v2.2.5

### What's New

- Light mode now pairs a warmer, light gray background with charcoal text for softer contrast.

### 更新内容

- 微调浅色模式配色，背景改为偏暖的浅灰色，搭配炭黑色文字，让阅读时的明暗对比更柔和。

## v2.2.4

### What's New

- Fine-tuned dark mode with a slightly lighter charcoal background and softer text contrast.

### 更新内容

- 微调深色模式配色，背景换成稍亮的深灰色，文字与背景的对比更柔和。

## v2.2.3

### What's New

- **Post-History Injection Frequency**: Added an **Injection frequency** dropdown (`Every turn`, `Every 3 turns`, `Every 5 turns`, `Every 8 turns`) under General Settings → Post-History Instructions, defaulting to every turn with automatic migration for existing settings.
- **Cache-Friendly Memory Deduplication**: When set to periodic injection (`> 1` turn), selected memories remain in the top system prompt to keep prompt cache prefixes stable and avoid losing memories on non-triggering turns, while being reinforced at the tail at the configured interval. When set to every turn, selected memories continue to move from the top system prompt to the tail without duplication.
- **Safer Tail Appending & Silent Wrapper**: Tail instructions are now appended dynamically to the last `user` message at request time (supporting both plain text and multimodal array payloads without mutating local chat history or IndexedDB), triggered by the request's user-turn count for consistent behavior across regenerations, and wrapped in a `<system_reminder>` block with a silent instruction so models follow rules without referencing them in character.
- **PWA Cache Update**: Service Worker cache updated to `vydin-pwa-v68`.

### 更新内容

- **尾部注入频率设置**：在「通用设置 → 尾部注入（Post-History Instructions）」的「自定义尾部指令」下方新增「注入频率」下拉选项（每轮 / 每 3 轮 / 每 5 轮 / 每 8 轮，默认每轮），并兼容旧版本数据自动补默认值。
- **缓存友好的记忆去重策略**：设为每轮时，勾选的记忆保持从顶部系统提示词移至尾部发送以避免重复；设为隔轮注入时，勾选的记忆保留在顶部系统提示词中（保障非触发轮次不丢失记忆且 Prompt Cache 前缀稳定），仅按设定频率在尾部周期性强化。
- **请求拼接优化与隐身包裹层**：仅在组装请求体时动态浅拷贝并追加到最后一条 `user` 消息末尾（同时兼容纯文本与多模态数组格式，不污染本地聊天历史 / IndexedDB），按当前请求体用户消息数触发以保证重新生成时轮次一致；发送时统一外包 `<system_reminder>` 静默指令层，防止模型在回复中提及或吐槽规则。
- **PWA 缓存更新**：Service Worker 缓存版本更新至 `vydin-pwa-v68`。

## v2.2.2

### What's New

- **Settings Navigation Polish**: Opening Settings (or returning to the mobile Settings list) no longer pre-selects General Settings by default; no category is highlighted until you choose one.
- **PWA Cache Update**: Service Worker cache updated to `vydin-pwa-v67`.

### 更新内容

- **设置页交互优化**：进入设置界面或移动端返回设置列表时不再默认选中「通用设置」，保持未选中状态直至手动点选具体设置项。
- **PWA 缓存更新**：Service Worker 缓存版本更新至 `vydin-pwa-v67`。

## v2.2.1

### What's New

- **Swipe-to-Open Sidebar**: Added smooth, finger-following horizontal swipe gestures to open and close the sidebar across the home screen, global and project chats, project views, memories, archives, and history—while avoiding conflicts with vertical scrolling, text inputs, modals, and the home persona switcher.
- **PWA Cache Update**: Service Worker cache updated to `vydin-pwa-v66`.

### 更新内容

- **滑动呼出侧边栏**：新增跟手横向滑动手势，在主界面、全局/项目对话、项目页、记忆、归档与历史记录界面均可右滑拉出侧边栏、左滑关闭，同时自动避开输入框、弹窗、横向滚动区域及主界面竖向角色切换。
- **PWA 缓存更新**：Service Worker 缓存版本更新至 `vydin-pwa-v66`。

## v2.2.0

### What's New

- **Post-History Instructions**: Added an optional Post-History Instructions section in General Settings, supporting both multi-select memory injection (automatically deduplicated from the top system prompt) and custom instructions. Content is appended dynamically at request time without persisting to chat history, keeping prefix prompt caches intact.
- **User Message Markdown Rendering**: Enabled XSS-safe Markdown rendering (`*italic*`, `**bold**`, `~~strikethrough~~`, etc.) with preserved line breaks in user message bubbles.
- **Cleaner API Payloads**: Automatically omitted the `tools` field when no tools are enabled and cleaned up redundant request wrapper overhead.
- **Thinking & Parameter Compatibility**:
  - Fixed `max_tokens` / `max_completion_tokens` handling so configured output limits take effect consistently across thinking models and gateways.
  - Generalized "Thinking Off" behavior across protocols and model capabilities—omitting unsupported `disabled` flags and lowering reasoning effort on mandatory adaptive-thinking and reasoning models to prevent 400 errors.
  - Omitted blank `temperature`, `top_p`, and `top_k` parameters by default, and stripped unsupported sampling fields for strict reasoning models.

### 更新内容

- **尾部指令注入（Post-History Instructions）**：在通用设置中新增可选的尾部指令配置，支持下拉多选已启用的记忆（自动与顶部系统提示词去重）并叠加自定义指令。内容仅在发送请求时动态附加，不写入聊天历史，不影响前缀缓存命中。
- **用户消息 Markdown 渲染**：为用户消息气泡接入防 XSS 的 Markdown 渲染，支持斜体、加粗、删除线等常见行内格式，并保留单换行排版。
- **请求体精简**：未启用工具时自动省略 `tools` 字段，清理多余的隐形包装文本，减少请求冗余。
- **通用思考模式与参数兼容**：
  - 修复部分思考模型与网关协议下 `max_tokens` / `max_completion_tokens` 输出上限未生效的问题。
  - 按协议与模型能力统一优化「关闭思考」逻辑：对强制自适应思考及纯推理模型自动避免发送会触发 400 报错的禁用参数，改为省略字段或降为低强度档位。
  - `temperature`、`top_p`、`top_k` 留空时默认不传，并在不支持自定义采样参数的推理模型上自动剥离。

## v2.0.0

### What's Changed
- **Vydin / Custom Persona Isolation**: Conversations, project conversations, global memories, global archives, project memories, project archives, history search, and auto-summarization are now strictly isolated between Vydin and Custom personas. Projects remain shared and isolate their contents once opened.
- **Backward-Compatible Migration**: Existing conversations with the Vydin watermark automatically stay under Vydin, while non-watermarked conversations migrate to Custom. Linked memories and archives follow their source conversation's persona.
- **Local API Key Encryption**: API keys and search keys stored locally in IndexedDB are now transparently encrypted at rest using Web Crypto (`AES-GCM-256`) with a non-extractable device-local key.
- **Release Notes Workflow**: GitHub Actions now reads release notes directly from `RELEASE_NOTES.md` by version tag.
- **Typography**: Token usage summary and details under replies now use the same body font (`var(--font-sans)`) with tabular numerals for a consistent look.
- **PWA Cache Update**: Service Worker cache updated to `vydin-pwa-v64`.

### 更新内容
- **Vydin / 自定义角色数据隔离**：普通对话列表、项目内对话列表、全局记忆与归档、项目记忆与归档、历史检索及自动总结均按 Vydin 与自定义角色彻底隔离。项目本身保持共享可见，进入项目后按当前角色隔离内容。
- **兼容旧版本数据迁移**：带有 Vydin 水印的历史对话自动归入 Vydin，无水印的对话归入自定义角色；关联对话生成的记忆与归档会自动跟随原对话归属。
- **API 密钥本地加密**：本地 IndexedDB 中保存的 API 密钥与搜索密钥现采用 Web Crypto（`AES-GCM-256`）与不可导出本地密钥进行透明静态加密，避免明文落盘。
- **发布说明工作流优化**：GitHub Actions 发布时将自动从 `RELEASE_NOTES.md` 按版本号读取对应的更新说明并打标签发布。
- **字体统一**：回复下方的 Token 计数与展开详情现统一使用正文字体（`var(--font-sans)`）并启用等宽数字对齐。
- **PWA 缓存更新**：Service Worker 缓存版本更新至 `vydin-pwa-v64`。

## v1.3.0

### What's Changed
- New default fonts pair Newsreader headings with Onest body text. Chinese text uses LXGW WenKai for headings and LXGW WenKai GB for body text. The handwritten Vydin wordmark stays the same.
- All five font files are bundled with the app. Vydin no longer contacts Google Fonts to load them.
- Choose Default or System in General Settings. Previous Serif and Mono selections switch to Default. System stays selected if you already use it.
- Open Font credits in About Vydin to see the type designers and license.
- The web app now caches fonts for offline use after the first successful load (vydin-pwa-v56).

### 更新内容
- 默认字体焕新。英文标题使用 Newsreader，正文使用 Onest。中文标题使用霞鹜文楷，正文使用霞鹜文楷 GB。保留 Vydin 手写字标。
- 5 个字体文件随应用打包，离线也能使用，无需连接 Google Fonts。
- 常规设置中的字体选项精简为「默认」和「系统」。原先选择衬线或等宽字体的用户将切换至「默认」，已选择「系统」的用户保持不变。
- 在「关于 Vydin」底部点「字体鸣谢」，可查看字体作者和许可。
- 网页版首次成功缓存后可离线加载字体，PWA 缓存更新至 vydin-pwa-v56。

## v1.2.0

### What's Changed
* Vertical Swipe Persona Switcher: Redesigned the home screen persona selector into a vertical click-and-swipe track (swipe up for Vydin, swipe down for Custom), supporting vertical swipe gestures across the empty home area with synced light/dark active indicator styling.
* Unified Vydin Wordmark (La Belle Aurore): Updated the Vydin brand wordmark to an offline-ready inline SVG rendered in the SIL OFL handwritten font La Belle Aurore, applied consistently across the home switcher, project persona dropdown, About Vydin page, and Vydin conversation watermarks (general chats, history, and project chats).
* PWA Cache Update: Bumped Service Worker cache to vydin-pwa-v55.

### 更新内容
* 主界面竖向滑动角色切换器：将主界面角色选择重构为上下结构的点击/滑动轨道开关（上滑切换 Vydin，下滑切换自定义），支持在主界面空白区域直接上下跟手滑动，并同步浅色与深色模式下的选中态样式。
* 统一 Vydin 手写体字标（La Belle Aurore）：使用 SIL OFL 开源可商用钢笔手写体 La Belle Aurore 生成离线内联 SVG 字标，同步更新主界面角色切换器、项目内角色下拉框、关于 Vydin 页面，以及侧边栏、聊天记录和项目对话中的 Vydin 对话水印。
* PWA 缓存更新：Service Worker 缓存版本更新至 vydin-pwa-v55。

## v1.1.4

### 更新体验
- 手动检查发现新版本时，先显示更新说明，不点亮小圆点。只有大版本升级会在启动时主动弹窗。
- 选「稍后再说」后，再点「立即更新」会重新检查。版本相同就开始下载，版本有变则先显示新的更新说明。
- 重新检查失败时，可选择继续下载上次检测到的安卓安装包。安装前仍会校验文件和签名。

### App updates
- Manual checks show release notes without adding a notification dot. Only major upgrades prompt at startup.
- After choosing Later, tap Update now to check again. The same version downloads directly. A different version shows its notes first.
- If the check fails, you can still try the last known Android build. File and signature verification still apply.

## v1.1.2

### 总结预览
- 全局和项目中的记忆、归档四个入口都能实时预览。顶部显示正在处理的对话数，例如「正在总结 3/12」。
- 当前条目自动展开，写完后只显示标题。手动展开的条目会保持打开，可以边看边改。
- 总结结束后，点扳手进入多选模式。可全选、取消全选或只添加勾选的条目。

### Summary previews
- Follow live memory and archive summaries in global and project views. Progress counts chats.
- Each entry opens as it streams and collapses to its title when complete. Entries you reopen stay open for editing.
- When processing ends, tap the wrench to select individual entries, select or clear all, and add your selection.

## v1.0.0

### Vydin for Android
Download **Vydin-v1.0.0.apk** below. Add your API key and choose a main model to start chatting.

- Chat with the built-in Vydin persona or customize your own assistant.
- Search chats, memories and archives separately, including within projects.
- Review and select individual summaries before adding them.
- Switch between English and Simplified Chinese, light and dark themes.

The preview app stores its data separately. Export your backup before uninstalling it.

### Android 首个正式版
下载下方的 **Vydin-v1.0.0.apk**，在设置中添加 API 密钥并选择主模型。

- 使用内置 Vydin 角色预设或自定义助手。
- 分别搜索对话、记忆和归档，项目内的搜索限定在当前项目。
- 展开总结草稿查看详情，按需单选或多选添加。
- 支持简体中文、英文与深浅色主题。

预览版与正式版的数据独立存储。卸载预览版前请先导出备份。
