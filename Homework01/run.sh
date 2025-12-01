#! /bin/bash

for file in ./*.java; do 
  name=${file::-5}
  if test ${file} -nt ${name}.class; then
    javac ${file}
  fi
done

source .env

if [ "${1,,}" == "main" ]; then 
  java $MAIN
elif [ "${1,,}" == "test" ]; then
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
