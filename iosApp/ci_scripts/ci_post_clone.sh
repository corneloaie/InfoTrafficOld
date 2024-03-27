#!/bin/sh

brew install openjdk

JDK_PATH=$(brew --prefix openjdk@21)

# Set JAVA_HOME
export JAVA_HOME="$JDK_PATH"

