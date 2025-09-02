#!/bin/sh


rm -rf out/*

javac -d out $(find . -name "*.java")

java -cp out academiadev.Main