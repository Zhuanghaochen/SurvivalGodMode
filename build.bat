@echo off
chcp 65001 >nul
where java >nul 2>nul || (echo 未找到 Java，请安装 JDK 25。 & pause & exit /b 1)
java -version
where gradle >nul 2>nul || (echo 未找到 Gradle，请安装 Gradle 9.4 或更新版本并加入 PATH。 & pause & exit /b 1)
gradle build
if errorlevel 1 (
  echo 构建失败，请检查上方错误信息。
) else (
  echo 构建成功：build\libs\survival-god-mode-1.0.0.jar
)
pause
