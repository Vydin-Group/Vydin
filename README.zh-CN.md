<p align="center"><img src="www/icon-logo.png" alt="Vydin" width="88"></p>

<h1 align="center">Vydin</h1>
<p align="center">一个轻量聊天应用。一个淡淡的男人。</p>
<p align="center"><a href="README.md">English</a> · <a href="https://github.com/Vydin-Group/Vydin/releases">版本下载</a> · <a href="BUILD.md">构建指南</a></p>

用自己的 API 密钥，选一个喜欢的模型开始聊天。你可以让主模型专心写作，另选一个模型负责检索。对话和设置保存在当前设备上。

## 开始使用

1. **Android**　有正式版后，从[发布页](https://github.com/Vydin-Group/Vydin/releases)下载对应的 APK。**网页端**　将 `www/` 目录里的文件部署到 HTTPS 站点。本地预览可在仓库根目录运行 `python -m http.server 8000 --directory www`，然后访问 [localhost](http://localhost:8000)。
2. 打开设置，添加服务商，填写 API 密钥并选择模型。
3. 开始聊天。写长篇时，可以把相关对话放进同一个项目，把常用设定存进记忆。

## 功能

- 切换 OpenRouter、Gemini、Vercel AI Gateway、DeepInfra 等服务。
- 搜索历史对话、归档聊天，导出 JSON 备份或 Markdown 文本。
- 查看输入与输出用量。服务商返回缓存数据时，也能查看缓存用量。
- 支持简体中文和英文，可切换浅色与深色主题。

## 数据与更新

浏览器与 Android 应用各自保存数据。清除站点数据或卸载前请先备份，分享备份时不要勾选包含 API 密钥。你选择的模型和搜索服务会收到处理请求所需的数据，费用由相应服务商收取。

默认在启动时检查 GitHub 正式版，成功检查后 72 小时内不会再次自动检查。可在通用设置中关闭，也可进入「关于 Vydin」手动检查。安装新版 APK 需要你确认。

## 制作

产品与设计由 Nine 负责。Gemini 协助开发，Sullivan（ChatGPT）协助构建发布和文档维护。
