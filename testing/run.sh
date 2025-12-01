#! /bin/bash

for file in $(find -name "*.java"); do 
  name=$(basename $file)
  if test ${file} -nt ${name%.*}.class; then
    javac ${file}

    if test "$(dirname $file)" != "."; then 
      find "$(dirname $file)" -name "*.class" -exec mv {} "$(pwd)" \;
    fi
  fi
done

source .env

if [ "${1,,}" == "main" ]; then 
  java $MAIN
elif [ -n $TEST ] && [ "${1,,}" == "test" ]; then
  java $TEST
elif test -n "$1"; then
  java $1
fi

: '
if test -n "$1"; then 
  java $1
elif test -n "$MAIN"; then 
  echo $MAIN
fi
'
