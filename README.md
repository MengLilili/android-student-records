# 学生信息管理 · Student records manager

[中文](#中文) · [English](#english) · `Student_Manger_System`

## 中文

管理菜单提供学生信息新增、查询、修改、删除与帮助入口，用户账户与学生记录分别由数据库辅助类处理。

### 运行环境与入口

- Java · Android SDK  `compileSdk 33` · `minSdk 24` · `targetSdk 33`
- Android Gradle Plugin 8.0.2 · Gradle 8.0 · 建议使用 JDK 17 运行 Gradle
- 应用标识  `com.example.student_manger_system`
- 启动页面  [Manger_Menu](app/src/main/java/com/example/student_manger_system/Manger_Menu.java) · [应用清单](app/src/main/AndroidManifest.xml) · [布局目录](app/src/main/res/layout)
- 相关实现
  - [StudentDBHelper](app/src/main/java/com/example/student_manger_system/database/StudentDBHelper.java) — 学生档案读写
  - [UserDBHelper](app/src/main/java/com/example/student_manger_system/database/UserDBHelper.java) — 用户记录读写
  - [Info_Query_Activity](app/src/main/java/com/example/student_manger_system/Info_Query_Activity.java) — 查询表单
  - [Log_in_Activity](app/src/main/java/com/example/student_manger_system/Log_in_Activity.java) — 登录界面
- 相关组件  SQLite
- [模块依赖](app/build.gradle) · [工程配置](settings.gradle) · [Gradle Wrapper](gradle/wrapper/gradle-wrapper.properties)

### 快速开始

1. 用 Android Studio 打开包含 `settings.gradle` 的工程根目录。安装 Android SDK Platform 33，选择上面的 Gradle JDK，并同步依赖。
2. 在工程根目录的 PowerShell 执行 `.\gradlew.bat :app:assembleDebug`，或在 Android Studio 选择 `app` 并运行。

### 操作与验证

使用虚构学号添加一条记录，按学号查询，修改一个字段并再次查询，最后只删除这条测试记录。

### 版本说明与限制

- 默认入口为管理菜单。登录页有把密码写入 SharedPreferences 的逻辑，演示时只使用虚构账号和数据。
- 本次按源码和配置整理，未在新环境重新构建或实测。

### 参考与来源

本说明依据该版本的源码、资源和构建配置整理。第三方库的版本见模块依赖，许可按各自项目说明执行。

---

## English

The management menu opens add, search, edit, delete and help screens. Separate database helpers handle users and student records.

### Environment and entry point

- Java · Android SDK  `compileSdk 33` · `minSdk 24` · `targetSdk 33`
- Android Gradle Plugin 8.0.2 · Gradle 8.0 · suggested JDK 17 for Gradle
- Application ID  `com.example.student_manger_system`
- Launcher  [Manger_Menu](app/src/main/java/com/example/student_manger_system/Manger_Menu.java) · [Manifest](app/src/main/AndroidManifest.xml) · [Layouts](app/src/main/res/layout)
- Related code
  - [StudentDBHelper](app/src/main/java/com/example/student_manger_system/database/StudentDBHelper.java) — student record storage
  - [UserDBHelper](app/src/main/java/com/example/student_manger_system/database/UserDBHelper.java) — user persistence
  - [Info_Query_Activity](app/src/main/java/com/example/student_manger_system/Info_Query_Activity.java) — search form
  - [Log_in_Activity](app/src/main/java/com/example/student_manger_system/Log_in_Activity.java) — sign-in form
- Components  SQLite
- [Module dependencies](app/build.gradle) · [Project settings](settings.gradle) · [Gradle Wrapper](gradle/wrapper/gradle-wrapper.properties)

### Getting started

1. Open the directory containing `settings.gradle` in Android Studio. Install Android SDK Platform 33, select the Gradle JDK above and sync dependencies.
2. Run `.\gradlew.bat :app:assembleDebug` in PowerShell at the project root, or select `app` and run it from Android Studio.

### Usage and verification

Create a fictional student record, search by student number, edit a field and search again. Delete only the test record.

### Revision notes and limitations

- The app opens the management menu. The login screen can store a password in SharedPreferences. Use fictional credentials and records only.
- Source and configuration reviewed. This copy has not been rebuilt or run on the new machine.

### References and attribution

This guide follows the source, resources and build files in this snapshot. See the module dependencies for library versions and consult each upstream project for its license.
