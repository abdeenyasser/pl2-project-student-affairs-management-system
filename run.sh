#!/bin/sh
mkdir -p out
javac -d out src/model/*.java src/io/*.java src/manager/*.java src/gui/*.java src/main/*.java && java -cp out main.Main
