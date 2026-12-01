# W1 收尾：把「可执行 jar」跑通（两条路）

验收标准：命令行 `java -jar xxx.jar` 能打印出你预期的那行输出。
Maven 只是"打包工具"之一，不是验收硬门槛；Maven 属于 ★4。

---

## 路线 A（10 分钟，先保住验收）

JDK 自带 `jar` 命令，不需要 Maven。工作区根目录已有 `JavaBaseQuickDemo.java`，直接用它。

```bash
# 1. 编译到 out 目录（指定包外默认包即可）
javac -encoding UTF-8 -d out JavaBaseQuickDemo.java

# 2. 打 jar，并指定入口类（c=create f=file e=entrypoint）
jar cfe app.jar JavaBaseQuickDemo -C out .

# 3. 验证（关键：进到"别的目录"再跑，证明不是靠当前目录的 class）
cd /c/Users/Songyj
java -jar /c/Users/Songyj/Desktop/JavaLearing/app.jar
```

**通过标准**：第 3 步能打印程序原本的输出，且当前目录里没有 `.class` 文件。

> 注意：如果 `JavaBaseQuickDemo` 里用了 `User` / `Response` 类，编译时要把它们一起带上：
> `javac -encoding UTF-8 -d out JavaBaseQuickDemo.java User.java Response.java`

---

## 路线 B（90–110 分钟，换成 Maven 标准结构）

### 目标目录结构

```
JavaLearing/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── com/rookie/demo/
                ├── App.java          <- 有 main 方法
                ├── User.java
                └── Response.java
```

### 1) 挪文件 + 加 package

- 根目录的 `JavaBaseQuickDemo.java / User.java / Response.java` 剪切到 `src/main/java/com/rookie/demo/`。
- 每个文件第 1 行加：`package com.rookie.demo;`（必须在 import 之前，且是文件第一行）。
- 类名建议改成 `App`，或保留 `JavaBaseQuickDemo`，但 pom 里的 mainClass 要和它一致。
- 根目录残留的 `.class` 删掉（已在 .gitignore 里，不影响 git）。

### 2) 手写 pom.xml（放在项目根目录，和 .gitignore 同级）

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>

  <groupId>com.rookie</groupId>
  <artifactId>java-learning</artifactId>
  <version>1.0.0</version>
  <packaging>jar</packaging>

  <properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
  </properties>

  <build>
    <plugins>
      <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-jar-plugin</artifactId>
        <version>3.4.1</version>
        <configuration>
          <archive>
            <manifest>
              <mainClass>com.rookie.demo.App</mainClass>
            </manifest>
          </archive>
        </configuration>
      </plugin>
    </plugins>
  </build>
</project>
```

能讲清的三件事：
- `groupId/artifactId/version` = 这个工程的坐标（唯一身份证）。
- `maven.compiler.source/target=17` = 用 JDK17 语法编译。
- `mainClass` = 写进 MANIFEST.MF，`java -jar` 靠它找到入口，所以必须写全包名。

### 3) 打包 + 运行

```bash
cd /c/Users/Songyj/Desktop/JavaLearing
mvn clean package
java -jar target/java-learning-1.0.0.jar
```

`target/java-learning-1.0.0.jar` 的命名规则 = `artifactId-version.jar`。

**通过标准**：`mvn clean package` 出现 `BUILD SUCCESS`，`java -jar` 打印正常输出，`target/` 已被 .gitignore 忽略。

### 4) 提交

```bash
git add pom.xml src .gitignore
git commit -m "W1: Maven 标准结构 + 可执行 jar"
git push
```

---

## 排错速查

| 现象 | 原因 | 处理 |
|---|---|---|
| `no main manifest attribute` | pom 没配 mainClass，或路线 A 漏了 `e` 参数 | 路线 A 用 `jar cfe`；路线 B 检查 mainClass 全限定名 |
| `Could not find or load main class` | package 声明与目录层级不一致 | `com.rookie.demo` 必须对应 `src/main/java/com/rookie/demo/` |
| `package does not exist` | 用了第三方库但没加 `<dependencies>` | W1 不用第三方库，先把 JDK 自带的跑通 |
| `mvn` 卡在下载 | 镜像未生效 | 检查 `C:\Users\Songyj\.m2\settings.xml` 里阿里云 mirror |
| 中文乱码 | 编码不一致 | pom 已加 UTF-8；javac 加 `-encoding UTF-8` |
