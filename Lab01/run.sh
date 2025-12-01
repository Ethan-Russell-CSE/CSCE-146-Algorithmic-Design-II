#! /bin/bash

for file in ./*.java; do 
  name=${file::-5}
  if test ${file} -nt ${name}.class; then
    javac ${file}
  fi
done

if test -n "$1"; then 
  java $1
fi
