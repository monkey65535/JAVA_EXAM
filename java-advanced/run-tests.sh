#!/usr/bin/env bash
# 运行 java-advanced 的练习自测（需要 JDK 17+）。
#   ./run-tests.sh            运行全部章节
#   ./run-tests.sh 10         只运行 ch10 AOP
#   ./run-tests.sh ch12       只运行 ch12 拦截器
#   ./run-tests.sh ch15-transaction
set -uo pipefail
cd "$(dirname "$0")"

major_of() {
  local v
  v=$("$1/bin/java" -version 2>&1 | head -1 | awk -F'"' '{print $2}')
  [ -z "$v" ] && { echo 0; return; }
  local m="${v%%.*}"
  if [ "$m" = "1" ]; then echo 8; else echo "$m"; fi
}

JDK_DIR=""
candidates=()
[ -n "${JAVA_HOME:-}" ] && candidates+=("$JAVA_HOME")
for d in "/c/Program Files/JetBrains"/IntelliJ\ IDEA*/jbr \
         "/c/Program Files/JetBrains"/IntelliJ\ IDEA*/jbrs/* \
         "$HOME"/.jdks/* \
         "/c/Program Files/Java"/* \
         "/c/Program Files/Eclipse Adoptium"/* \
         "/c/Program Files/Zulu"/* \
         "/c/Program Files/Microsoft"/jdk-*; do
  [ -d "$d" ] && candidates+=("$d")
done

for d in "${candidates[@]}"; do
  if [ -x "$d/bin/java" ] || [ -x "$d/bin/java.exe" ]; then
    m=$(major_of "$d")
    if [ "$m" -ge 17 ] 2>/dev/null; then JDK_DIR="$d"; break; fi
  fi
done

if [ -z "$JDK_DIR" ]; then
  echo "未找到 JDK 17+。Spring Boot 3.x 至少需要 JDK 17。"
  echo "请安装 JDK 17+（或使用 IDEA 自带的 JBR），并设置 JAVA_HOME 后重试。"
  exit 1
fi

export JAVA_HOME="$JDK_DIR"
export PATH="$JDK_DIR/bin:$PATH"
export MAVEN_OPTS="${MAVEN_OPTS:-} -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8"
echo "使用 JDK: $JDK_DIR ($( "$JDK_DIR/bin/java" -version 2>&1 | head -1 ))"

if ! command -v mvn >/dev/null 2>&1; then
  echo "未找到 mvn，请确认 Maven 3.9+ 已加入 PATH。"
  exit 1
fi

if [ $# -ge 1 ]; then
  sel="$1"
  if [[ "$sel" =~ ^[0-9]+$ ]]; then sel=$(printf "ch%02d" "$sel"); fi
  mod=$(ls -d "${sel}"* 2>/dev/null | head -1)
  if [ -z "$mod" ] || [ ! -d "$mod" ]; then
    echo "找不到章节模块: $1"
    echo "可选模块:"; ls -d ch* 2>/dev/null | sed 's/^/  /'
    exit 2
  fi
  echo "只运行模块: $mod"
  exec mvn -pl "$mod" -am test
fi

exec mvn -fae test
