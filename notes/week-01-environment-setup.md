# 第 1 周 · 阶段 0：开发环境搭建操作清单

> 配套总路线：`java-backend-learning-plan.md`
> 本周预算：必做 6 小时（Session 1 / 2 / 5，每次约 2 小时）；数据库环境（原 Session 3 / 4，4 小时）延后到第 5 周末或第 6 周前
> 完成标准：本文末尾验收清单中的"本周必做"全部打勾，即可进入第 2 周（Java 基础）；数据库相关项在第 6 周开始前补齐

---

## 你的机器现状（2026-12-02 检测）

| 项目 | 状态 | 说明 |
| --- | --- | --- |
| 操作系统 | Windows 10 21H2（build 19044.5608） | Docker Desktop 新版要求 22H2（19045）+，本文给了两条路线 |
| JDK | 已装 JDK 8（Temurin 1.8.0_492） | `JAVA_HOME` 指向 JDK 8，必须切换到 21，但**不要卸载 8** |
| Git | 已装 2.46.2 | 直接可用 |
| Maven | 未安装 | 本文安装 3.9.x |
| Docker | 未安装 | 见 Session 3（已延后）的路线 A / B |
| IntelliJ IDEA | 未安装 | 本文安装免费社区版 |
| DBeaver / Postman | 未安装 | Session 4（已延后）安装 |
| winget | 不可用 | 全部采用官网安装包，不依赖命令行包管理器 |
| 虚拟化 | 未验证 | Session 3（已延后）第一步检查，Docker 必须开启 |

**重要前提**：Spring Boot 3 最低要求 JDK 17，你现有的 JDK 8 无法用于后续所有代码。本周的核心任务之一就是把默认 JDK 切到 21。

---

## 怎么用这份文档

1. **本周按 Session 1 → 2 → 5 的顺序做**。Session 3 / 4（Docker、MySQL、Redis、客户端）已延后，第 5 周末或第 6 周前再做。每个 Session 末尾有"验证"，全部通过再进入下一个。
2. **每个命令都在指定终端执行**。本文标了 `PowerShell`、`Git Bash`、`Ubuntu (WSL)`，不要混用。
3. **环境变量修改后必须新开终端**，旧窗口不会生效。
4. **超过 40 分钟卡住就跳过**：先把问题记到 `notes/week-01-environment.md`，继续能做的部分，周末集中排查或来问我。
5. 所有下载默认放到 `D:\software\installers`（先建好这个目录），安装路径尽量不含空格和中文。

### 本周时间安排

| 次序 | 建议时间 | 内容 | 时长 |
| --- | --- | --- | --- |
| Session 1 | 第 1 天晚 | JDK 21 + IntelliJ IDEA | 2h |
| Session 2 | 第 2 天晚 | Maven + Git 仓库 | 2h |
| Session 5 | 第 3 天晚 | Hello Java + 提交 + 环境笔记 | 2h |
| ~~Session 3~~ | 延后 | ~~Docker + MySQL~~ → 第 5 周末 / 第 6 周前 | 2h |
| ~~Session 4~~ | 延后 | ~~Redis + DBeaver + Postman/Apifox~~ → 第 5 周末 / 第 6 周前 | 2h |

> 为什么延后：前 4 周的 Java 基础完全用不到数据库，第一次真正使用 MySQL 是第 6 周（JDBC）。Win10 21H2 装 Docker 需要先升级 22H2 或走 WSL2，单独留出整块时间成功率更高。本周做完 Session 1 / 2 / 5（6 小时）即可进入第 2 周，余下 4 小时记在延后账上。

---

## 第 0 步：开工前准备（约 30 分钟，可并入 Session 1）

### 0.1 检查磁盘和内存

- 磁盘：C 盘至少留 20 GB（JDK ≈ 300 MB、IDEA ≈ 2 GB、Docker 镜像 ≈ 2 GB、Maven 仓库后续会到 2–5 GB）。
- 内存：建议 16 GB；8 GB 也能跑，但同时开 IDEA + MySQL + Redis 会比较吃紧。

### 0.2 建好目录

打开 **Git Bash**，执行：

```bash
mkdir -p /d/software/installers
mkdir -p /d/study/java
```

说明：`/d/` 在 Git Bash 里就是 `D:\`。

### 0.3 建好笔记文件

```bash
mkdir -p /d/study/java/notes
code /d/study/java/notes/week-01-environment.md   # 没装 VS Code 就先跳过，Session 5 再建
```

### 0.4 提前下载的安装包清单

按顺序下载到 `D:\software\installers`（网络慢就边下边做 Session 1）：

| # | 工具 | 版本要求 | 官方下载页 | 安装包类型 |
| --- | --- | --- | --- | --- |
| 1 | Eclipse Temurin JDK | 21（LTS） | https://adoptium.net/temurin/releases/?version=21 | `.msi`（x64） |
| 2 | IntelliJ IDEA Community | 最新版 | https://www.jetbrains.com/idea/download/ | `.exe`（Windows） |
| 3 | Apache Maven | 3.9.x | https://maven.apache.org/download.cgi | `-bin.zip` |
| 4 | Docker Desktop（路线 A，延后下载） | 最新版 | https://www.docker.com/products/docker-desktop/ | `.exe` |
| 5 | DBeaver Community | 最新版 | https://dbeaver.io/download/ | `.exe` |
| 6 | Postman 或 Apifox | 最新版 | https://www.postman.com/downloads/ 或 https://apifox.com/ | `.exe` |

### 0.5 注册账号（只做需要的）

- GitHub 或 Gitee：托管学习仓库（必需，Session 5 用）。
- Docker Hub：可选。只拉公开镜像不登录也能用。
- JetBrains 账号：可选，社区版不需要登录也能用。

---

## Session 1（2h）：JDK 21 + IntelliJ IDEA

### 1.1 先确认旧 JDK 的环境变量位置（5 分钟）

打开 **PowerShell**（普通窗口即可），执行：

```powershell
[Environment]::GetEnvironmentVariable("JAVA_HOME","Machine")
[Environment]::GetEnvironmentVariable("JAVA_HOME","User")
```

记下结果：

- 如果 **Machine** 有值（很可能是 JDK 8 的路径），后面改 Machine 级的 `JAVA_HOME`，需要管理员权限。
- C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot
- 如果只有 **User** 有值，改用户级即可。

再执行，看看 PATH 里有哪些 Java 相关条目：

```powershell
[Environment]::GetEnvironmentVariable("Path","Machine") -split ';' | Select-String -Pattern 'jdk|java'
[Environment]::GetEnvironmentVariable("Path","User")    -split ';' | Select-String -Pattern 'jdk|java'
```
- C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin
- C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin
- C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\jre\bin



**要记住两种常见情况**：

- 情况 1：PATH 里是 `%JAVA_HOME%\bin` 这种引用 → 只改 `JAVA_HOME` 即可。
- 情况 2：PATH 里是写死的 `...\jdk-8.0.492.9-hotspot\bin` → 必须删掉这条，换成 `%JAVA_HOME%\bin`。
- 情况 3：出现 `C:\Program Files\Common Files\Oracle\Java\javapath` → 这是 Oracle 的转发器，若它在 PATH 前面会导致 `java -version` 一直是旧版本，需要删掉或后移。

### 1.2 安装 JDK 21（20 分钟）

1. 双击下载好的 Temurin 21 `.msi`。
2. 安装向导到 **Custom Setup** 这一步时，把下面三个功能都设为 **Will be installed on local hard drive**：
   - `Set JAVA_HOME variable`（自动写 `JAVA_HOME`）
   - `JavaSoft (Oracle) registry keys`
   - `Add to PATH`
3. 安装路径保持默认（`C:\Program Files\Eclipse Adoptium\...`）。
4. 完成后打开资源管理器，进入 `C:\Program Files\Eclipse Adoptium\`，**复制 JDK 21 文件夹的完整路径**，例如：
   `C:\Program Files\Eclipse Adoptium\jdk-21.0.9.11-hotspot`
   你的版本号可能不同，以实际文件夹名为准。

### 1.3 配置 JAVA_HOME 和 PATH（15 分钟）

> 安装器勾选了自动配置的话，先跳到 1.4 验证；不通过再回来手动配置。

**图形界面方式（推荐，最稳）**：

1. 按 `Win + R`，输入 `sysdm.cpl`，回车。
2. 切到 **高级** → **环境变量**。
3. 在 **系统变量**（或用户变量，看 1.1 的结果）里找到 `JAVA_HOME`：
   - 有：选中 → 编辑 → 值改成 JDK 21 的完整路径。
   - 没有：新建 → 变量名 `JAVA_HOME` → 变量值填 JDK 21 路径。
4. 编辑同一作用域的 `Path`：
   - 删除写死的 JDK 8 路径（如 `...\jdk-8.0.492.9-hotspot\bin`）和 Oracle `javapath`。
   - 新建一条 `%JAVA_HOME%\bin`，并用 **上移** 按钮移到最前面。
   - 保存。
5. 如果 1.1 发现 JDK 8 在 **系统变量** 里，而你在用户变量里加 21：**系统 PATH 优先于用户 PATH**，必须把系统变量里的 JDK 8 条目删掉或替换，否则还是 8。
6. 一路点 **确定** 保存。

**命令行方式（改 Machine 级需要管理员 PowerShell）**：

```powershell
# 以管理员身份打开 PowerShell 后执行，路径换成你自己的
[Environment]::SetEnvironmentVariable(
  "JAVA_HOME",
  "C:\Program Files\Eclipse Adoptium\jdk-21.0.9.11-hotspot",
  "Machine"
)
```

不要用命令直接拼接 `Path`，容易把 PATH 写坏；PATH 一律用上面的图形界面改。

### 1.4 验证 JDK（5 分钟）

**关闭所有已打开的终端**（包括 IDEA、VS Code 的终端），重新打开 **PowerShell**：

```powershell
java -version
javac -version
echo $env:JAVA_HOME
where.exe java
```

期望结果：

```text
openjdk version "21.0.x" ...
javac 21.0.x
C:\Program Files\Eclipse Adoptium\jdk-21.0.9.11-hotspot
C:\Program Files\Eclipse Adoptium\jdk-21.0.9.11-hotspot\bin\java.exe
```

`where.exe java` 的第一行必须是 JDK 21；如果第一行还是 1.8，回到 1.3 调整 PATH 顺序。

### 1.5 安装 IntelliJ IDEA（30 分钟）

1. 双击 IDEA 安装包。
2. 安装选项：
   - 勾选 **Create Desktop Shortcut**（创建桌面快捷方式）。
   - 勾选 **Add "bin" folder to the PATH**（可选，方便命令行执行 `idea`）。
   - 勾选 **.java** 文件关联。
3. 安装完成后启动，首次引导：
   - 不导入旧设置（Import Settings → Do not import）。
   - 主题随意（Dark 即可）。
   - 可安装 **Chinese (Simplified) Language Pack** 插件（可选）。
4. 验证 JDK：`File` → `Project Structure` → `SDKs`，应能看到 21；没有就点 `+` → `Add JDK` → 选择 `C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot`。

### 1.6 IDEA 基础设置（10 分钟）

打开 `File` → `Settings`（或 `Ctrl + Alt + S`），按下面设置：

| 位置 | 设置 |
| --- | --- |
| `Editor` → `File Encodings` | Global / Project / Default 全部 `UTF-8`，勾选 `Transparent native-to-ascii conversion` |
| `Build, Execution, Deployment` → `Compiler` → `Java Compiler` | Project bytecode version 选 `21`（若提示） |
| `Editor` → `General` → `Auto Import` | 勾选自动导入（Add unambiguous imports on the fly） |
| `Build, Execution, Deployment` → `Build Tools` → `Maven` | 先保持 Bundled，Session 2 装完 Maven 再回来改 |

> 不要安装来路不明的"破解插件"或修改 hosts，社区版免费且够用。

### Session 1 验证

- [ ] 新开的 PowerShell 里 `java -version` 显示 21.x，`javac -version` 显示 21.x
- [ ] `where.exe java` 第一行是 JDK 21 路径
- [ ] IDEA 能正常打开，`Project Structure → SDKs` 里有 21

---

## Session 2（2h）：Maven + Git 仓库

### 2.1 安装 Maven（30 分钟）

1. 解压 `apache-maven-3.9.x-bin.zip` 到 `D:\software\`，得到例如：
   `D:\software\apache-maven-3.9.9`
   （不要解压到 `Downloads`，也不要保留双层目录。）
2. 打开 `sysdm.cpl` → 环境变量：
   - 系统变量（或用户变量）新建 `MAVEN_HOME` = `D:\software\apache-maven-3.9.9`
   - 编辑 `Path` → 新建 `%MAVEN_HOME%\bin` → 上移到靠前位置。
3. 保存后**新开 PowerShell**，验证：

```powershell
mvn -v
```

期望输出包含：

```text
Apache Maven 3.9.x
Maven home: D:\software\apache-maven-3.9.9
Java version: 21.0.x, vendor: Eclipse Adoptium
```

如果 `Java version` 显示 1.8，说明 `JAVA_HOME` 没切成功，回到 1.4 排查。

### 2.2 配置 Maven 镜像和本地仓库（20 分钟）

国内直接连 Maven Central 可能很慢，配置阿里云镜像。

1. 确认目录存在：`C:\Users\admin\.m2`（Git Bash 里是 `~/.m2`），没有就新建。
2. 新建或编辑 `C:\Users\admin\.m2\settings.xml`，内容如下：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 https://maven.apache.org/xsd/settings-1.0.0.xsd">

  <!-- 本地仓库目录，避免占用 C 盘；目录会自动创建 -->
  <localRepository>D:/maven-repo</localRepository>

  <mirrors>
    <mirror>
      <id>aliyun-public</id>
      <name>Aliyun Public</name>
      <url>https://maven.aliyun.com/repository/public</url>
      <!-- 只镜像 central，避免影响后续可能的特殊仓库 -->
      <mirrorOf>central</mirrorOf>
    </mirror>
  </mirrors>
</settings>
```

3. 验证配置是否生效：

```powershell
mvn help:system
```

首次执行会下载插件，输出里能看到 `http://maven.aliyun.com` 相关地址，并在 `D:\maven-repo` 下生成文件，即成功。

4. 回到 IDEA：`Settings` → `Build, Execution, Deployment` → `Build Tools` → `Maven`：
   - `Maven home path`：`D:\software\apache-maven-3.9.9`
   - `User settings file`：`C:\Users\admin\.m2\settings.xml`
   - `JDK for importer`：21
   - `Runner` → `VM Options`：`-Dfile.encoding=UTF-8`

### 2.3 配置 Git（10 分钟）

首次使用 Git 必须先设置身份，否则提交会失败。打开 **Git Bash**：

```bash
git config --global user.name "你的名字"
git config --global user.email "你的邮箱@example.com"
git config --global init.defaultBranch main
git config --global core.autocrlf true
git config --global core.quotepath false
git config --global --list
```

逐条说明：

| 配置 | 作用 |
| --- | --- |
| `user.name` / `user.email` | 提交记录的作者信息，填真实可识别信息 |
| `init.defaultBranch main` | 新仓库默认分支叫 `main`，和 GitHub 一致 |
| `core.autocrlf true` | Windows 换行符自动转换，避免跨平台 diff 噪音 |
| `core.quotepath false` | 中文文件名正常显示，不转义成八进制 |

### 2.4 创建学习仓库骨架（30 分钟）

```bash
cd /d/study/java
mkdir -p java-backend-journey
cd java-backend-journey
mkdir -p notes hello-java/src/main/java/com/learn
git init
```

此时目录结构：

```text
java-backend-journey/
├── notes/
└── hello-java/
    └── src/main/java/com/learn/
```

创建 `.gitignore`（仓库根目录，内容如下）：

```gitignore
# 编译产物
target/
*.class

# IDE
.idea/
*.iml
*.iws
.vscode/

# 日志
*.log
logs/

# 环境与密钥（绝不提交）
.env
*.local
*.pem

# 系统文件
Thumbs.db
.DS_Store
```

创建 `README.md`（仓库根目录，内容如下）：

```markdown
# Java Backend Journey

从前端工程师转向 Java 后端的学习仓库。
主线项目：电商后台管理系统（JDK 21 + Spring Boot 3 + MySQL 8 + Redis 7）。

## 目录结构

- `hello-java/`：第 1 周 Hello World 工程
- `notes/`：每周学习笔记与环境记录
- `docker-compose.yml`：本地 MySQL / Redis 环境（第 5 周末 / 第 6 周前添加）
- `shop-backend/`：电商后台后端服务（第 10 周创建）
- `shop-admin/`：管理端前端（后期）

## 学习进度

| 周次 | 阶段 | 状态 |
| --- | --- | --- |
| 第 1 周 | 阶段 0：环境搭建 | 进行中 |
| 第 2–5 周 | 阶段 1：Java 基础 | 未开始 |
```

先做第一次提交：

```bash
git status
git add .gitignore README.md
git commit -m "chore: init learning repo skeleton"
```

### Session 2 验证

- [ ] `mvn -v` 显示 Maven 3.9.x + Java 21
- [ ] `mvn help:system` 成功，`D:\maven-repo` 已生成
- [ ] `git config --global --list` 能看到 name / email / main
- [ ] 仓库第一次 commit 成功，`git log --oneline` 有记录

---

## Session 3（2h）：Docker + MySQL —— ⏸ 本周跳过，延后执行

> **第 5 周末或第 6 周前再做**，本周先按 Session 1 → 2 → 5 走完，不必打开本节。
> 延后原因：前 4 周用不到数据库；Docker 在 Win10 21H2 上需要升级系统或走 WSL2，值得单独留时间。

### 3.1 先检查虚拟化和 WSL2（15 分钟）

Docker 在 Windows 上依赖 WSL2，先确认硬件虚拟化已开启。

1. 打开任务管理器 → **性能** → **CPU**，看"虚拟化"是否为 **已启用**。
   或 PowerShell 执行：

```powershell
(Get-CimInstance Win32_Processor).VirtualizationFirmwareEnabled
```

返回 `True` 即已开启。若是 `False`：重启进 BIOS，开启 `Intel VT-x` / `AMD-V`（不同主板叫法不同）。

2. 检查 WSL：

```powershell
wsl --status
wsl -l -v
```

3. 如果报"未安装"或列表为空，**以管理员身份打开 PowerShell**，执行：

```powershell
dism.exe /online /enable-feature /featurename:Microsoft-Windows-Subsystem-Linux /all /norestart
dism.exe /online /enable-feature /featurename:VirtualMachinePlatform /all /norestart
```

然后**重启电脑**，重启后执行：

```powershell
wsl --set-default-version 2
wsl --update
wsl --install -d Ubuntu
```

安装 Ubuntu 后首次启动，按提示设置 UNIX 用户名和密码（记到笔记里）。

> 若 `wsl --install` 无法从商店拉取，去 Microsoft Store 搜索 "Ubuntu" 手动安装，再执行 `wsl --set-default-version 2`。

### 3.2 安装 Docker（40 分钟，二选一）

你的系统是 Win10 21H2（19044）。新版 Docker Desktop 官方要求 Win10 22H2（19045）+，所以有两条路：

#### 路线 A：升级系统 + Docker Desktop（推荐，操作最简单）

适合：愿意更新 Windows、希望有图形界面、后续跟更多教程一致。

1. 升级系统：`设置` → `更新和安全` → `Windows 更新` → 检查更新，升级到 22H2（通常是一个小的启用包，重启一次）。
2. 用 `winver` 确认版本变成 19045。
3. 双击 Docker Desktop 安装包，全程默认：
   - 勾选 **Use WSL 2 instead of Hyper-V**（默认就是）。
   - 安装完成后**重启电脑**。
4. 启动 Docker Desktop，首次会提示接受协议；等左下角出现 **Engine running**。
5. 新开 PowerShell 验证（见 3.3）。

> 许可提醒：Docker Desktop 个人学习免费；如果用于公司商业项目，需确认公司是否已有订阅。

#### 路线 B：不升级系统，WSL2 + Ubuntu 内安装 Docker Engine

适合：不想动系统，能接受在 WSL 里执行 Docker 命令。

1. 按 3.1 装好 WSL2 + Ubuntu。
2. 打开 **Ubuntu（WSL）** 终端，依次执行（官方脚本）：

```bash
sudo apt-get update
sudo apt-get install -y ca-certificates curl
sudo install -m 0755 -d /etc/apt/keyrings
sudo curl -fsSL https://download.docker.com/linux/ubuntu/gpg -o /etc/apt/keyrings/docker.asc
sudo chmod a+r /etc/apt/keyrings/docker.asc

echo "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/ubuntu $(. /etc/os-release && echo "${UBUNTU_CODENAME:-$VERSION_CODENAME}") stable" | sudo tee /etc/apt/sources.list.d/docker.list > /dev/null

sudo apt-get update
sudo apt-get install -y docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin

sudo usermod -aG docker $USER
```

3. **关闭并重新打开 Ubuntu 终端**（让用户组生效），然后：

```bash
docker version
docker compose version
docker run --rm hello-world
```

4. 路线 B 的注意事项：
   - 所有 `docker` / `docker compose` 命令都在 **Ubuntu 终端**里执行，不是在 Git Bash。
   - 项目在 `D:\study\java\java-backend-journey`，在 WSL 里的路径是 `/mnt/d/study/java/java-backend-journey`，可以直接 `cd` 过去执行 compose。
   - Windows 上的 Java 程序访问 `localhost:3306` / `localhost:6379` 即可，WSL2 会自动转发端口。

### 3.3 验证 Docker（5 分钟）

**路线 A** 在 PowerShell 或 Git Bash 执行；**路线 B** 在 Ubuntu 执行：

```bash
docker version
docker compose version
docker run --rm hello-world
```

期望：`docker version` 同时有 `Client` 和 `Server` 两段；`hello-world` 输出 `Hello from Docker!`。
只有 Client 没有 Server，说明 Docker 引擎没启动（路线 A 把 Docker Desktop 打开）。

### 3.4 编写 docker-compose.yml（20 分钟）

在仓库根目录 `D:\study\java\java-backend-journey` 新建 `docker-compose.yml`：

```yaml
name: java-backend-journey

services:
  mysql:
    image: mysql:8.4
    container_name: shop-mysql
    restart: unless-stopped
    environment:
      MYSQL_ROOT_PASSWORD: root_dev_pwd
      MYSQL_DATABASE: shop_dev
      MYSQL_USER: shop
      MYSQL_PASSWORD: shop_dev_pwd
      TZ: Asia/Shanghai
    ports:
      - "127.0.0.1:3306:3306"
    volumes:
      - mysql-data:/var/lib/mysql
    command:
      - --character-set-server=utf8mb4
      - --collation-server=utf8mb4_0900_ai_ci

  redis:
    image: redis:7.4
    container_name: shop-redis
    restart: unless-stopped
    ports:
      - "127.0.0.1:6379:6379"
    volumes:
      - redis-data:/data
    command: ["redis-server", "--appendonly", "yes"]

volumes:
  mysql-data:
  redis-data:
```

设计说明（知道为什么这么写就行）：

| 配置 | 原因 |
| --- | --- |
| `127.0.0.1:3306:3306` | 只允许本机访问，避免局域网其他机器连你的开发库 |
| `MYSQL_DATABASE/USER/PASSWORD` | 首次启动自动建库 `shop_dev` 和账号 `shop`，省去手动 SQL |
| `mysql:8.4` | 当前 LTS 版本，和路线文档一致 |
| 命名卷 `mysql-data` / `redis-data` | 容器删了数据还在 |
| `--appendonly yes` | Redis 开启 AOF 持久化，重启不丢数据 |

> 这些密码只用于本地开发，不要复用到任何真实环境，也不要写进公开仓库的业务配置。

### 3.5 启动 MySQL + Redis（15 分钟）

在仓库根目录执行（路线 A 用 PowerShell/Git Bash；路线 B 在 Ubuntu）：

```bash
docker compose up -d
docker compose ps
```

`docker compose ps` 两个服务都应是 `Up` / `running`。MySQL 首次初始化需要 10–30 秒，期间 `ps` 可能显示 `starting`，属正常。

查看日志（`Ctrl + C` 退出，不会停容器）：

```bash
docker compose logs mysql
docker compose logs redis
```

验证 MySQL：

```bash
docker exec -it shop-mysql mysql -ushop -pshop_dev_pwd -e "SHOW DATABASES; SELECT VERSION();"
```

期望能看到 `shop_dev`，版本为 `8.4.x`。

验证 Redis：

```bash
docker exec -it shop-redis redis-cli ping
docker exec -it shop-redis redis-cli set hello world
docker exec -it shop-redis redis-cli get hello
```

期望依次输出 `PONG`、`OK`、`world`。

### 3.6 常见启动失败处理

| 现象 | 处理 |
| --- | --- |
| `port is already allocated` | 本机已有 MySQL/Redis。PowerShell 执行 `netstat -ano | findstr :3306`，找到 PID 后用任务管理器结束，或把 compose 里的端口改成 `13306:3306`（后续连接串跟着改） |
| MySQL 容器反复重启 | 执行 `docker compose logs mysql` 看错误；如果是初始化残留，执行 `docker compose down -v` 后重新 `up -d`（**会删除数据库数据**，仅在首次搭建时使用） |
| 拉镜像很慢/超时 | 耐心等待或配置可信任的镜像加速；不要用来路不明的公共加速地址 |
| 路线 B 里 `docker` 权限不足 | 确认已执行 `usermod -aG docker $USER`，并且重新打开了 Ubuntu 终端 |

### Session 3 验证

- [ ] `docker version` 同时显示 Client 和 Server
- [ ] `docker compose ps` 中 mysql 和 redis 都是运行状态
- [ ] `SHOW DATABASES` 能看到 `shop_dev`
- [ ] Redis `ping` 返回 `PONG`

---

## Session 4（2h）：Redis 进阶验证 + 数据库客户端 + 接口工具 —— ⏸ 本周跳过，延后执行

> **第 5 周末或第 6 周前再做**。
> Postman/Apifox 不依赖 Docker，确实可以提前安装，但第 10 周才真正用得上，和本节一起延后即可。

### 4.1 Redis 基本操作练习（20 分钟）

在 Ubuntu 或 PowerShell 执行（保持容器运行）：

```bash
docker exec -it shop-redis redis-cli
```

进入交互模式后依次输入，观察结果：

```text
SET user:1:name "张三"
GET user:1:name
EXPIRE user:1:name 60
TTL user:1:name
DEL user:1:name
GET user:1:name
EXIT
```

目的：先建立"Redis 是 key-value + 过期时间"的直觉，第 21 周会系统学。

### 4.2 安装 DBeaver 并连接 MySQL（40 分钟）

1. 安装 DBeaver Community（双击安装包，默认下一步）。
2. 首次启动若提示下载驱动，允许。
3. 点左上角 **新建连接**（插头图标）→ 选 **MySQL** → 下一步。
4. 填写：

| 字段 | 值 |
| --- | --- |
| Server Host | `localhost` |
| Port | `3306` |
| Database | `shop_dev` |
| Username | `shop` |
| Password | `shop_dev_pwd` |
| Save password | 勾选（仅本地学习环境） |

5. 点 **Driver properties**，确认/添加：
   - `allowPublicKeyRetrieval` = `true`
   - `useSSL` = `false`
6. 点 **Test Connection**，首次会下载 MySQL 驱动。出现绿色对勾即成功，点完成。
7. 打开 SQL 编辑器，执行：

```sql
SELECT VERSION();
SHOW DATABASES;
```

能看到 `8.4.x` 和 `shop_dev` 即可。

**如果连接报 `Public Key Retrieval is not allowed`**：回到第 5 步加 `allowPublicKeyRetrieval=true`。

**如果报认证插件错误**：MySQL 8.4 默认 `caching_sha2_password`，请使用较新版本 DBeaver；仍不行再在容器里执行：

```bash
docker exec -it shop-mysql mysql -uroot -proot_dev_pwd -e "ALTER USER 'shop'@'%' IDENTIFIED WITH caching_sha2_password BY 'shop_dev_pwd';"
```

### 4.3 安装 Postman 或 Apifox（30 分钟，二选一）

两者能力接近，选一个即可；后续接口调试都用它。

**Postman**：

1. 安装并启动，可跳过登录（Skip and go to the app）。
2. 新建 Workspace，命名 `java-backend-journey`。
3. 新建 Collection，命名 `shop-api`。
4. 新建 Environment，命名 `local`，添加变量：
   - `baseUrl` = `http://localhost:8080`
   - `token` = 空字符串
5. 新建一个请求 `GET {{baseUrl}}/actuator/health` 保存（现在访问会失败，第 10 周有服务后再用）。

**Apifox**（国内网络更顺，自带文档能力）：

1. 安装并启动，可跳过登录或注册免费账号。
2. 新建项目 `java-backend-journey`。
3. 新建环境 `local`，添加 `baseUrl` = `http://localhost:8080`。
4. 新建接口 `GET /actuator/health` 保存。

### Session 4 验证

- [ ] Redis 交互练习全部执行成功
- [ ] DBeaver 能连上 `shop_dev`，`SELECT VERSION()` 返回 8.4.x
- [ ] Postman/Apifox 已建好 workspace、环境变量和第一个请求

---

## Session 5（2h）：Hello Java + 提交 + 环境笔记

### 5.1 创建 Maven 工程文件（20 分钟）

目录已经建好：`hello-java/src/main/java/com/learn/`。

在 `hello-java/pom.xml` 写入：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>

  <groupId>com.learn</groupId>
  <artifactId>hello-java</artifactId>
  <version>1.0.0</version>
  <packaging>jar</packaging>

  <properties>
    <maven.compiler.release>21</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
  </properties>
</project>
```

在 `hello-java/src/main/java/com/learn/App.java` 写入：

```java
package com.learn;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class App {

    public static void main(String[] args) {
        String javaVersion = System.getProperty("java.version");
        String javaVendor = System.getProperty("java.vendor");
        String now = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("Hello, Java " + javaVersion + " (" + javaVendor + ")");
        System.out.println("当前时间: " + now);
        System.out.println("JAVA_HOME: " + System.getenv("JAVA_HOME"));
    }
}
```

> 注意目录名必须是 `src/main/java`，这是 Maven 的约定，写错会编译不到。

### 5.2 命令行构建并运行（15 分钟）

Git Bash 执行：

```bash
cd /d/study/java/java-backend-journey/hello-java
mvn -q clean package
java -cp target/classes com.learn.App
```

期望输出：

```text
Hello, Java 21.0.x (Eclipse Adoptium)
当前时间: 2026-12-xx xx:xx:xx
JAVA_HOME: C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot
```

三条信息同时验证了：JDK 21 生效、Maven 能编译、环境变量正确。

> `-q` 是 quiet，成功时不打印一堆日志；第一次执行会下载插件，可能慢 1–2 分钟。

### 5.3 在 IDEA 中打开并运行（20 分钟）

1. IDEA → `File` → `Open` → 选择：
   `D:\study\java\java-backend-journey\hello-java\pom.xml`
2. 弹窗选 **Open as Project**，等待右下角 Maven 导入完成。
3. 确认右下角 Project SDK 是 21（不是就 `File` → `Project Structure` → `Project` → SDK 选 21）。
4. 打开 `App.java`，点击 `main` 方法左侧绿色三角 → `Run 'App.main()'`。
5. 下方 Run 窗口应输出和 5.2 一致的内容。

### 5.4 提交本周成果（15 分钟）

```bash
cd /d/study/java/java-backend-journey
git status
git add .gitignore README.md hello-java notes
git commit -m "feat: add hello-java and week-01 notes"
git log --oneline
```

此时至少有 2 个 commit（骨架 + 本次）。

**可选：推送到远程仓库**

先在 GitHub/Gitee 新建**私有**仓库 `java-backend-journey`（不要勾选初始化 README），然后：

```bash
git remote add origin <你的仓库地址>
git push -u origin main
```

HTTPS 地址首次推送需要输入账号和 token（GitHub 不再支持密码，用 Personal Access Token）；SSH 地址需要先配置 SSH key。

### 5.5 写环境笔记（20 分钟）

创建 `notes/week-01-environment.md`，内容模板：

```markdown
# 第 1 周环境记录（2026-12-xx）

## 版本与路径

| 组件 | 版本 | 安装路径 / 位置 |
| --- | --- | --- |
| JDK | 21.0.x | C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot |
| Maven | 3.9.x | D:\software\apache-maven-3.9.x |
| Maven 本地仓库 | - | D:\maven-repo |
| IDEA | 2025.x | - |
| Docker | （延后） | 第 5 周末 / 第 6 周前补齐 |
| MySQL | （延后） | 第 5 周末 / 第 6 周前补齐 |
| Redis | （延后） | 第 5 周末 / 第 6 周前补齐 |
| DBeaver | （延后） | 第 5 周末 / 第 6 周前补齐 |

## 环境变量

- JAVA_HOME = ...
- MAVEN_HOME = ...
- PATH 中 Java 顺序：...

## 本地账号（仅开发环境）

| 服务 | 账号 | 密码 | 库 |
| --- | --- | --- | --- |
| MySQL root | root | root_dev_pwd | - |
| MySQL 业务账号 | shop | shop_dev_pwd | shop_dev |
| Redis | 无 | 无（仅本机） | - |

## 常用命令

> 以下 Docker 命令在补齐数据库环境（第 5 周末 / 第 6 周前）后使用。

```bash
# 启动 / 停止本地依赖
docker compose up -d
docker compose stop
docker compose ps

# 进 MySQL
docker exec -it shop-mysql mysql -ushop -pshop_dev_pwd shop_dev

# 进 Redis
docker exec -it shop-redis redis-cli
```

## 本周踩坑与解决

1. （记录现象、原因、解决办法）
```

### 5.6 最后提交笔记

```bash
git add notes/week-01-environment.md README.md
git commit -m "docs: add week-01 environment notes"
```

### 5.7 更新 README 进度

把 README 里"阶段 0：环境搭建"的状态改成 `已完成`，再提交一次：

```bash
git add README.md
git commit -m "docs: mark stage 0 complete"
```

---

## 本周验收清单

### 本周必做（全部打勾即可进入第 2 周）

- [ ] `java -version` 和 `javac -version` 都是 21.x
- [ ] `where.exe java` 第一行是 JDK 21
- [ ] `mvn -v` 显示 Maven 3.9.x 且 Java 21
- [ ] `mvn help:system` 成功，本地仓库在 `D:\maven-repo`
- [ ] IDEA 能打开 `hello-java`，SDK 为 21
- [ ] `hello-java` 在命令行和 IDEA 中都能运行
- [ ] Git 仓库 ≥ 4 个 commit，工作区干净（`git status` 无未提交内容）
- [ ] `notes/week-01-environment.md` 完成，README 进度已更新

### 延后验收（第 5 周末或第 6 周前完成，进入第 6 周时必须全部打勾）

- [ ] `docker version` 有 Client + Server
- [ ] `docker compose ps` 中 mysql / redis 都在运行
- [ ] MySQL 业务账号 `shop` 能连接 `shop_dev`
- [ ] DBeaver 执行 `SELECT VERSION()` 返回 8.4.x
- [ ] Redis `ping` 返回 `PONG`，`set/get` 正常
- [ ] Postman/Apifox 环境 `local` 已建好

---

## 本周产出物

```text
java-backend-journey/
├── .gitignore
├── README.md
├── hello-java/
│   ├── pom.xml
│   └── src/main/java/com/learn/App.java
└── notes/
    └── week-01-environment.md
```

延后补齐时（第 5 周末 / 第 6 周前）将新增 `docker-compose.yml`，以及本地运行中的两个容器：`shop-mysql`、`shop-redis`。

---

## 常见问题速查表

| 现象 | 原因 | 解决办法 |
| --- | --- | --- |
| `java -version` 仍是 1.8 | PATH 顺序或 `JAVA_HOME` 没切 | `where.exe java` 看第一条；调整系统 PATH，确保 `%JAVA_HOME%\bin` 在最前；新开终端 |
| `'mvn' 不是内部或外部命令` | `MAVEN_HOME` / PATH 没配好 | 检查 `%MAVEN_HOME%\bin` 是否加入 Path，重开终端 |
| `mvn -v` 里 Java 是 1.8 | Maven 用 `JAVA_HOME` | 修正 `JAVA_HOME` 到 21 |
| Maven 下载依赖超时 | 未配置镜像或网络问题 | 检查 `settings.xml`；执行 `mvn -U clean package` 重试 |
| Docker Desktop 提示系统版本不满足 | Win10 21H2 低于新版要求 | 升级到 22H2，或走 Session 3 路线 B |
| WSL 报 `0x80370102` | 虚拟化未开启 | BIOS 开启 VT-x / AMD-V；确认 Hyper-V/WSL 功能已启用 |
| `3306` / `6379` 端口被占用 | 本机已有 MySQL/Redis | `netstat -ano | findstr :3306` 找 PID 处理，或改映射端口 |
| MySQL 容器启动后马上退出 | 初始化失败或数据卷残留 | `docker compose logs mysql`；首次可 `docker compose down -v` 重来 |
| DBeaver 报 `Public Key Retrieval is not allowed` | MySQL 8 认证方式 | 驱动属性加 `allowPublicKeyRetrieval=true` |
| 控制台中文乱码 | 编码不一致 | IDEA 全部设 UTF-8；PowerShell 先执行 `chcp 65001`；Maven 加 `-Dfile.encoding=UTF-8` |
| IDEA 报找不到 JDK | SDK 未配置 | `Project Structure` → `SDKs` → `Add JDK` 选 21 目录 |
| `docker compose` 命令不存在 | 只装了旧版 compose | 装 Docker Desktop，或 Ubuntu 里装 `docker-compose-plugin` |

---

## 安全与习惯提醒

1. **密码只用于本地**：`root_dev_pwd` / `shop_dev_pwd` 不要出现在任何真实环境或公开代码里。
2. **端口只绑本机**：延后创建的 compose 里已写成 `127.0.0.1:3306:3306`，不要改成 `0.0.0.0`。
3. **密钥不进仓库**：以后接真实配置时用 `.env` + 环境变量，`.env` 已在 `.gitignore` 中。
4. **不关闭杀毒/防火墙**：Docker 弹窗询问网络权限时按需放行，不要全局关闭。
5. **每天至少一次 commit**：环境搭好后的学习也保持这个习惯，代码和笔记都要有痕迹。
6. **不安装破解版 IDEA**：社区版免费够用，破解包有安全风险。

---

## 下周预告（第 2 周，阶段 1 开始）

- 内容：Java 语法速通 + 面向对象 + 集合框架
- 产出：命令行版"商品库存管理"的第一版（内存存储）
- 开工前只需要：本周必做验收全绿，`git status` 干净
- 待办：第 5 周末或第 6 周前补 Session 3 / 4（Docker + MySQL + Redis + DBeaver + Postman/Apifox）

> 完成本周后告诉我，我会按你实际踩到的坑调整第 2 周的清单。
