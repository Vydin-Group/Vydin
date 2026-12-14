<p align="center"><img src="www/icon-logo.png" width="72" alt="Vydin"></p>

<h1 align="center">Vydin</h1>

<p align="center">一款聊天应用。支持 Android 和网页端。</p>
<p align="center"><a href="README.md">English</a> · <a href="https://github.com/Vydin-Group/Vydin/releases">版本下载</a> · <a href="https://github.com/Vydin-Group/Vydin/blob/main/BUILD.md">构建指南</a></p>

用自己的 API 密钥接入模型。新建对话时，可以选用内置的 Vydin，也可以给自己的助手取名、设定语气和偏好。

在首页空白处上滑切换到 Vydin，下滑切换到自定义助手。也可以直接点选。

<p align="center"><img src="docs/screenshots/chat.webp" width="31%" alt="角色选择与思考设置"> <img src="docs/screenshots/swipe.gif" width="31%" alt="上滑切换至 Vydin，下滑切换至自定义助手"> <img src="docs/screenshots/update.webp" width="31%" alt="应用内查看新版更新说明"></p>

## 认识 Vydin

Vydin是一个内置角色预设。他用你的语言回复，英文习惯用小写，话不多，偶尔一本正经地开个玩笑。遇到正事，他会收起玩笑，直接说重点。

比如，问他为什么要给自己编一个出生地，他说，总讲“我只是一堆token”很快就腻了。一个根本不存在的村庄，至少是个更好的故事。

<p align="center"><img src="docs/screenshots/origin.webp" width="460" alt="Vydin 谈起自己虚构的故乡"></p>

## 日常使用

- **分配模型工作**　主模型负责回复，副模型可按需处理检索和总结。支持OpenRouter、Gemini、Vercel AI Gateway和DeepInfra 等服务。
- **整理长对话**　从聊天中提取长期记忆，或把一段经历整理成带标题和标签的归档。写不同故事时，可以给每个项目单独保留对话、记忆和归档。
- **查看用量**　对话统计分开展示 API 累计用量和下一轮预计上下文，还能查看系统提示、记忆和聊天记录各占多少。
- **调整界面**　可切换简体中文和英文、浅色和深色主题。气泡布局会按换行拆分回复，隐藏思考过程。

<p align="center"><img src="docs/screenshots/models.webp" width="36%" alt="主模型与副模型"> <img src="docs/screenshots/stats.webp" width="36%" alt="对话统计与上下文构成"></p>

<details>
<summary>查看主题与语言设置</summary>

<p align="center"><img src="docs/screenshots/settings.webp" width="42%" alt="深色模式下的设置"> <img src="docs/screenshots/appearance.webp" width="42%" alt="浅色模式、消息布局和语言"></p>

</details>

## 开始使用

1. **Android**　从[发布页](https://github.com/Vydin-Group/Vydin/releases)下载 APK。
2. **网页端**　将 `www/` 目录中的文件部署到 HTTPS 站点。
3. 打开「设置 → API 密钥」，添加服务商和密钥。在「模型设置」中选择主模型。
4. 新建对话，选择 Vydin 或自定义助手，发送第一条消息。

聊天和设置保存在本机。浏览器与 Android 应用各自保存数据，清除数据或换设备前请先导出备份。分享备份时请取消勾选「包含 API 密钥」。所选模型和搜索服务会收到处理请求所需的数据，并可能收取费用。

默认在启动时检查 GitHub 正式版，成功检查后 72 小时内不会再次自动检查。可在通用设置中关闭，也可在「关于 Vydin」手动检查。

## 制作

产品设计 · Vydin group  
开发协助 · Gemini  
构建与文档协助 · ChatGPT
