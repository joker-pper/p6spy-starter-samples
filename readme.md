# p6spy-starter-samples

[<img alt="lang-中文" src="https://img.shields.io/badge/lang-中文-success"/>](readme.md) [<img alt="lang-English" src="https://img.shields.io/badge/lang-English-success"/>](readme_en.md) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

p6spy starter 配套示例工程。

- `main` 分支与 `4.x` 分支保持同步
- `2.x` 分支：适配 Spring Boot 2.x
- `3.x` 分支：适配 Spring Boot 3.x
- `4.x` 分支：适配 Spring Boot 4.x

## 🧪 spring-data-jpa-sample
### 📝 说明
- MySQL 配置文件：`application-mysql.yml`
  > 需要自行修改数据库连接配置（账号、密码、数据库名），**无需手动建表**
- H2 配置文件：`application-h2.yml`
  > 当前激活的 Spring Profile
- `spy.properties`：P6Spy 核心配置文件

### 🖼️ 效果截图
- MySQL
  ![mysql](spring-data-jpa-sample/src/jietu/mysql.png)
- H2
  ![h2](spring-data-jpa-sample/src/jietu/h2.png)

## 🧩 推荐 IDEA 插件

> 配套开发插件，提升 Maven / Gradle 项目版本管理体验

- **Maven With Me(MPVP)**：Maven项目版本管理插件，实现版本快速升级/回退、版本展示、依赖搜索、徽章生成及SDK配置同步，让繁琐的版本管理工作变简单，节省您的宝贵时间和心力！
- **Gradle With Me(GPVP)**：Gradle项目版本管理插件，实现版本快速升级/回退、版本展示、依赖搜索、徽章生成及SDK相关配置、Gradle构建配置同步等功能，让繁琐的版本管理工作变简单，节省您的宝贵时间和心力！

## 📚 p6spy-starter 使用文档
详见：
- GitHub：https://github.com/joker-pper/p6spy-starter
- Gitee：https://gitee.com/joker-pper/p6spy-starter


## 💖 赞赏支持

如果 `p6spy-starter` 或 `p6spy-starter-samples` 帮到了你，简化了项目 SQL 日志接入、节省了你的开发调试时间，欢迎给作者一点鼓励。

💰 赞赏不分金额大小，你的支持是开源持续更新的动力。

- 方式1：GitHub Sponsors

- 方式2：微信赞赏码

![WeChat-Reward-Code](https://plugins.wlhhd.cn/img/qrcode_for_wxzsm.jpg)

⭐ 也可以点 Star 收藏项目、分享给更多开发者。