#!/bin/bash

echo "🚀 Starting Tender Aggregator System..."

# Set JAVA_HOME to the JBR version
export JAVA_HOME=/Users/ishaanyadav/Library/Java/JavaVirtualMachines/jbr-17.0.14/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH

# Build classpath from Maven dependencies
CLASSPATH="target/classes"

# Add all JAR files from Maven repository
M2_REPO="$HOME/.m2/repository"

# Spring Boot dependencies
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot/3.1.0/spring-boot-3.1.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot-autoconfigure/3.1.0/spring-boot-autoconfigure-3.1.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot-starter/3.1.0/spring-boot-starter-3.1.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot-starter-web/3.1.0/spring-boot-starter-web-3.1.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot-starter-thymeleaf/3.1.0/spring-boot-starter-thymeleaf-3.1.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot-starter-json/3.1.0/spring-boot-starter-json-3.1.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/boot/spring-boot-starter-tomcat/3.1.0/spring-boot-starter-tomcat-3.1.0.jar"

# Spring Framework
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-core/6.0.9/spring-core-6.0.9.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-context/6.0.9/spring-context-6.0.9.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-beans/6.0.9/spring-beans-6.0.9.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-web/6.0.9/spring-web-6.0.9.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-webmvc/6.0.9/spring-webmvc-6.0.9.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-aop/6.0.9/spring-aop-6.0.9.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-expression/6.0.9/spring-expression-6.0.9.jar"

# Thymeleaf
CLASSPATH="$CLASSPATH:$M2_REPO/org/thymeleaf/thymeleaf-spring6/3.1.1.RELEASE/thymeleaf-spring6-3.1.1.RELEASE.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/thymeleaf/thymeleaf/3.1.1.RELEASE/thymeleaf-3.1.1.RELEASE.jar"

# Tomcat
CLASSPATH="$CLASSPATH:$M2_REPO/org/apache/tomcat/embed/tomcat-embed-core/10.1.8/tomcat-embed-core-10.1.8.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/apache/tomcat/embed/tomcat-embed-el/10.1.8/tomcat-embed-el-10.1.8.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/apache/tomcat/embed/tomcat-embed-websocket/10.1.8/tomcat-embed-websocket-10.1.8.jar"

# Jackson
CLASSPATH="$CLASSPATH:$M2_REPO/com/fasterxml/jackson/core/jackson-databind/2.15.0/jackson-databind-2.15.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/com/fasterxml/jackson/core/jackson-core/2.15.0/jackson-core-2.15.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/com/fasterxml/jackson/core/jackson-annotations/2.15.0/jackson-annotations-2.15.0.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/com/fasterxml/jackson/datatype/jackson-datatype-jsr310/2.15.0/jackson-datatype-jsr310-2.15.0.jar"

# Logging
CLASSPATH="$CLASSPATH:$M2_REPO/ch/qos/logback/logback-classic/1.4.7/logback-classic-1.4.7.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/ch/qos/logback/logback-core/1.4.7/logback-core-1.4.7.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/slf4j/slf4j-api/2.0.7/slf4j-api-2.0.7.jar"

# Lombok
CLASSPATH="$CLASSPATH:$M2_REPO/org/projectlombok/lombok/1.18.26/lombok-1.18.26.jar"

# Other dependencies
CLASSPATH="$CLASSPATH:$M2_REPO/jakarta/annotation/jakarta.annotation-api/2.1.1/jakarta.annotation-api-2.1.1.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/yaml/snakeyaml/1.33/snakeyaml-1.33.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/apache/commons/commons-logging/1.2/commons-logging-1.2.jar"
CLASSPATH="$CLASSPATH:$M2_REPO/org/springframework/spring-jcl/6.0.9/spring-jcl-6.0.9.jar"

echo "✅ Starting application on http://localhost:8080"
echo "📁 Press Ctrl+C to stop"
echo ""

# Run the application
java -cp "$CLASSPATH" com.tenderaggregator.TenderAggregatorApplication
