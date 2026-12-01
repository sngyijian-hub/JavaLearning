# 每日学习卡自动化 · 执行记录

## 2026-11-19（首次，准备期）
- 状态：日期早于 W1(11-23)，输出准备期卡片；用户已提前动手 W1，故卡片聚焦 W1 欠账（HTTP 6 接口、Maven jar、Git push/commit 数、WSL2 选做）+ LeetCode 2 题。
- 记忆：docx v1 与 HTML v2 均设为长期记忆；确认 v2 为权威，修正 M2 归属 W17、W18 改为 Python/FastAPI。
- 未改动日期锚点与里程碑。等待用户回复进度后进入反馈评估流程。

## 2026-11-24（W1 D2，周二）
- 现场核查：docs/api-design.md 仍为 M（未提交）；commit 已≥10；Maven 打包仍未开始。
- 卡片主线：补回第 5、6 条 JSON 样例并 commit → 手打 pom.xml + mvn package + java -jar → WSL2 仅 wsl --status 检查（选做）。
- 并行轨：LC 27 移除元素 + LC 26 删除有序重复项（若昨日 283/1 未做则先补）。
- 提醒聚焦「改一半不收尾」失分模式：每完成一项立刻 commit。
- 等待用户进度反馈后走评估流程。

## 2026-11-25（W1 D3，周三）
- 现场核查：commit=10 ✅ 但 `docs/api-design.md` 仍为 M（已第 3 天未提交）；第 5、6 条 JSON 样例已补回 ✅；仍无 pom.xml / src / target（Maven 完全未开始）；mvn 3.9.9 与 JDK17 命令均正常。
- 卡片主线：①先 commit+push 接口文档收尾（15min）②Maven 三步：手写 pom → 建 src/main/java 并给类加 package → mvn clean package + java -jar（105min）③WSL2 仅状态检查（选做）。
- 并行轨：LC 121 + LC 88（数组双指针），27/26 若未做先补。
- 风险：W1 验收 11-29 仅剩 Maven 一项未过，若 11-26 仍未跑通则 11-27 起砍掉全部 ★3 与 WSL2。
- 等待用户进度反馈后走评估流程。

## 2026-11-26（W1 D4，周四）
- 现场核查：工作区 clean，commit=11 ✅，api-design.md 已入库（连续 3 天的「改完不提交」问题解决）；`.class` 未被跟踪、.gitignore 已含 *.class ✅；仍无 pom.xml / src（Maven 第 4 天未动）；mvn 3.9.9 + JDK17 正常。
- 卡片主线：①HTTP 6 接口口述复核（20min，收尾）②Maven 三步：手写 pom（compiler 17 + jar-plugin mainClass）→ 源码移入 src/main/java 加 package → mvn clean package + java -jar（100min）③WSL2 仅状态检查（15min 选做）。
- 并行轨：LC 88 合并两个有序数组 + LC 136 只出现一次的数字。
- 风险升级：W1 验收 11-29 只剩 4 天，Maven 连挂 3 天；若 11-26 结束仍无 jar，11-27 起砍掉全部 ★3 与 WSL2，只保 Maven + 刷题。
- 等待用户进度反馈后走评估流程。

## 2026-11-27（W1 D5，周五）
- 现场核查：工作区仍无 pom.xml / src / target，Maven 连续第 5 天未动；commit=11 ✅ 接口文档在库；仅有根目录散落的 .java/.class（JavaBaseQuickDemo/User/Response）。W1 验收 11-29 仅剩 2 天。
- 已按 11-26 记录的升级规则触发：今日砍掉全部 ★3 与 WSL2，只保 Maven 打包 + 口述复核 + 刷题。时长 190min。
- 卡片给了可直接抄的 pom.xml 骨架（compiler 17 + jar-plugin mainClass）+ 目录迁移与 `mvn clean package` / `java -jar` 命令，目标是今天必须出 jar。
- 并行轨：LC 136 只出现一次的数字 + LC 169 多数元素（备选 189 轮转数组）。
- 本次未收到进度反馈，台账未追加；等待回复后走评估流程。若今日仍无 jar，W1 验收（11-29）将失败，需在周日复盘时明确 Maven 顺延至 W2 并计入连续未过周数。

## 2026-11-28（W1 D6，周六）
- 现场核查：工作区仍无 pom.xml / src / target（Maven 连续第 6 天未动）；commit=11 ✅；根目录仍有散落 .java/.class；JDK17.0.21 + Maven3.9.9 正常。
- 关键决策：把「可执行 jar」与「Maven」拆成两条路——路线 A 用 JDK 自带 `jar cfe`（20min）先保 W1 验收（验收只看 `java -jar` 能跑，Maven 属★4），路线 B 再换 Maven 标准结构（110min）。避免第 7 天继续被同一个坑卡死。
- 卡片 5 项：jar(★5) / 6 接口口述(★5) / Maven pomp+src(★4) / WSL2 状态检查(★3) / LC283 裸做二刷 + LC189 轮转数组。合计≈235min。
- 新增交付：`Notes/W1-收尾-可执行jar与Maven.md`（两条路命令 + pom.xml 全文 + 5 条排错对照表），已 present_files。
- 明日 11-29 为 W1 验收日：只认 jar 跑通 + ≥10 commit + 6 接口设计；Maven 未通则顺延 W2 并记连续未过 1 周。未收到进度反馈，台账未追加。

## 2026-11-23（W1 D1，正式开营日）
- 现场核查：git commit=8（W1 需≥10）；`docs/api-design.md` 6 条已填但存 3 处硬错（第3条 JSON 缺引号/拼写 succcess；第5条失败码写 200 应 404，且 204 带了 body；第6条登录路径误用 `/api/users/{id}`、入参误用 id）；无 pom.xml、无 target（Maven 打包未做）。
- 卡片主线：修接口文档 3 错 + 口述 201/204/400/401 → commit 补到 ≥10 → Maven 打包可执行 jar 跑通；WSL2 仍为 ★3 选做。
- 并行轨启动：LC 1 两数之和（哈希）+ LC 283 移动零（双指针）。
- W1 验收日 = 2026-11-29（周日），三项：≥10 commit / java -jar 跑通 / 6 接口设计。未触发止损。
- 同日 13:44 重复触发一次，卡片内容不变，未重复追加台账。

## 2026-11-20（D-3，准备期）
- 现场核查：Git 仓库 sngyijian-hub/JavaLearning 已有 7 次 commit（W1 需 ≥10）；docs/api-design.md 仅第 1、2 条完成，3–6 条仍为空模板；无 pom.xml（Maven 已装 C:\dev\maven\bin，jar 打包未做）。
- 卡片主线：接口 3–6 落盘（抄→注→遮写）→ commit 补到 ≥10 → 手打可执行 jar；WSL2 继续砍（★★★选做）；并行轨 W2 才启动，今天只给 2 题热身（LC 1 / 283）。
- 未触发止损（连续 2 周才算）。日期锚点未改：W1 仍 11-23 起，验收仍 11-22/11-23 前的三项。
- 用户偏好已二次确认并写入 user MEMORY.md（学习资源必须给具体 URL / B站关键词）。


## 2026-12-01（W2 D2，周二）
- 现场核查：commit=11 ✅；仍无 pom.xml / src / target / jar ❌（Maven 从 11-23 起连续 7 天未动）；WSL2 已装 Ubuntu（Version 2, Stopped）✅；Notes/W1-收尾-可执行jar与Maven.md 仍未提交（??）。
- W1 验收判定（11-29）：2/3 通过 —— 六接口✅、commit 11 次✅、可执行 jar ❌ → 连续未过 1 周，未触发止损（需连续 2 周）。
- 台账已追加 2 行（W1 验收行 + 今日行）。
- 卡片 4 项：①补 W1 jar（40min，jar cfe 保底→Maven 标准结构）②Linux 命令行四件事建目录/搜内容/杀进程/改文件（75min，本周唯一验收点）③WSL2 装 openjdk-17-jdk+maven 并编译运行（40min）④选做 Bandit 0–5 / vimtutor（20min）；并行轨 LC 26 + LC 88；合计 205min。
- 资源已按用户长期偏好给具体入口：OverTheWire Bandit、explainshell、微软 WSL 文档、runoob、vimtutor、B站关键词。
- 未收到进度反馈，等待回复后走评估流程；若 W2 验收（12-06）仍不过则触发止损，砍 W17 前端深度。
