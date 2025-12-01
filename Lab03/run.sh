#! /bin/bash

for file in ./*.java; do 
  name=${file::-5}
  regex=${name}\$?.*\.class
  for class in $(find -regex $regex); do
    if test $file -nt $class; then
      javac ${file}
      break
    fi
  done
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
