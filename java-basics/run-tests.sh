#!/usr/bin/env bash
# 编译并运行全部 Java 基础练习的自测（Git Bash / macOS / Linux）
# 用法：在 Git Bash 里执行  ./run-tests.sh
set -e

DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR"

JAVAC="javac"
JAVA="java"

if ! command -v javac >/dev/null 2>&1; then
  # 兼容：javac 不在 PATH，但本机装了 JDK 的情况（优先 JAVA_HOME，再试常见路径）
  for candidate in "$JAVA_HOME/bin/javac" "/c/Program Files/Java/jdk-17/bin/javac" "/c/Program Files/Java/jdk-1.8/bin/javac"; do
    if [ -f "$candidate" ] || [ -f "$candidate.exe" ]; then
      JAVAC="$candidate"
      JAVA="${candidate%javac}java"
      break
    fi
  done
fi

if ! command -v "$JAVAC" >/dev/null 2>&1 && [ ! -f "$JAVAC" ] && [ ! -f "$JAVAC.exe" ]; then
  echo "找不到 javac。请先安装 JDK 17（大纲推荐），并确认 JAVA_HOME 配置正确。"
  exit 1
fi

echo "使用的编译器: $JAVAC"
rm -rf build/classes
mkdir -p build/classes

# 相对路径传参，避免 Git Bash 下 /c/... 路径不被 Windows 版 javac 识别
find src -name "*.java" > build/sources.txt
"$JAVAC" -encoding UTF-8 -d build/classes @build/sources.txt

"$JAVA" -Dfile.encoding=UTF-8 -cp build/classes com.practice.common.AllTests
