# java-backend-2027 🚀

## 🎯 项目目标

在 2027 年前具备 Java 后端独立开发能力，构建扎实的计算机基础与工程化思维。

## 📅 Week 1 (12.08 - 12.13)：工具链打通与工程化起步

### ✅ 核心产出

- [x] 成功创建并克隆 GitHub 远程仓库。
- [x] 跑通本地开发环境：JDK 17、IntelliJ IDEA、Maven 3.9.16、MySQL 8。
- [x] 完成第一个 Java 程序 `Hello World` 并成功打包。
- [x] 掌握 Git 基本工作流与 IDEA 调试技巧。

### 🧠 知识点沉淀

1. **Git 核心与进阶**：
   - 熟练使用 `commit`, `branch`, `merge`, `push`。
   - 掌握了冲突解决机制（理解了 `ours` 和 `theirs` 的本质）。
   - 了解了 `reset`（本地撤销）与 `revert`（远程安全撤销）的区别。
   - 学会配置 `.gitignore` 屏蔽多余文件。
2. **Maven 基础**：
   - 理解 `pom.xml` 结构，手动搭建了 Maven 骨架。
   - 跑通 `mvn clean package`，成功生成 `target` 目录及 jar 包。
3. **IDEA 调试**：
   - 掌握 Debug 模式（绿色小虫子）。
   - 熟练使用断点、`F8` (Step Over) 单步调试，通过 Variables 面板观察数组越界（`ArrayIndexOutOfBoundsException`）。

### 🕳️ 踩坑与排雷记录 (Troubleshooting)

- **网络与代理**：由于本地网络环境限制，直接访问 GitHub 失败。最终采用 `gh-proxy.com` 镜像代理成功克隆代码。
- **身份认证**：GitHub 废弃了密码认证，通过生成 Personal Access Token (PAT) 配合 Git Credential Manager 解决了认证问题。
- **环境变量**：解决了 MySQL 命令行找不到命令的问题（需配置系统 `Path` 变量）。
- **路径规范**：发现误将 `Hello.java` 创建在 `.idea` 目录下，导致 Git 切换分支时报错。通过清理错误文件并规范使用 `src` 源码目录解决。

### 🚀 下周计划 (Week 2)

- 正式进入 Java 基础语法学习（数据类型、循环、面向对象）。
- 掌握基础算法与数据结构在 Java 中的实现。
