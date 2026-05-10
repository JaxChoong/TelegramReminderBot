#!/bin/bash

# Always navigate to the correct folder so Maven finds the pom.xml
cd /home/jax/coding/reminder || exit

# Execute the Java program with the arguments passed by OpenClaw
mvn exec:java -q -Dexec.mainClass="com.jax.reminder.Main" -Dexec.args="add $1 '$2'"
