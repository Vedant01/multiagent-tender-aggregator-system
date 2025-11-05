#!/bin/bash

# Multi-agent Tender Aggregator System - Run Script

echo "🚀 Starting Tender Aggregator System..."
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed or not in PATH"
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java 17 or higher is required. Current version: $JAVA_VERSION"
    exit 1
fi

echo "✅ Java version: $(java -version 2>&1 | head -n 1)"
echo ""

# Navigate to project directory
cd "$(dirname "$0")"

# Kill any existing instance
echo "🔄 Stopping any existing instance..."
pkill -f TenderAggregatorApplication 2>/dev/null
sleep 2

# Check if target/classes exists
if [ ! -d "target/classes" ]; then
    echo "❌ Application not compiled. Please compile first using your IDE or Maven."
    exit 1
fi

# Start the application
echo "🎯 Starting application on http://localhost:8080"
echo ""
echo "Press Ctrl+C to stop the application"
echo "=================================="
echo ""

# Run with proper classpath
/Users/ishaanyadav/Library/Java/JavaVirtualMachines/jbr-17.0.14/Contents/Home/bin/java \
    -cp "target/classes:$HOME/.m2/repository/org/springframework/boot/spring-boot/3.1.0/spring-boot-3.1.0.jar:$HOME/.m2/repository/org/springframework/boot/spring-boot-autoconfigure/3.1.0/spring-boot-autoconfigure-3.1.0.jar:$HOME/.m2/repository/org/springframework/spring-context/6.0.9/spring-context-6.0.9.jar:$HOME/.m2/repository/org/springframework/spring-web/6.0.9/spring-web-6.0.9.jar:$HOME/.m2/repository/org/springframework/spring-webmvc/6.0.9/spring-webmvc-6.0.9.jar:$HOME/.m2/repository/org/springframework/boot/spring-boot-starter-web/3.1.0/spring-boot-starter-web-3.1.0.jar:$HOME/.m2/repository/org/springframework/boot/spring-boot-starter-thymeleaf/3.1.0/spring-boot-starter-thymeleaf-3.1.0.jar:$HOME/.m2/repository/org/thymeleaf/thymeleaf-spring6/3.1.1.RELEASE/thymeleaf-spring6-3.1.1.RELEASE.jar:$HOME/.m2/repository/org/thymeleaf/thymeleaf/3.1.1.RELEASE/thymeleaf-3.1.1.RELEASE.jar:$HOME/.m2/repository/org/apache/tomcat/embed/tomcat-embed-core/10.1.8/tomcat-embed-core-10.1.8.jar:$HOME/.m2/repository/org/projectlombok/lombok/1.18.26/lombok-1.18.26.jar:$HOME/.m2/repository/org/slf4j/slf4j-api/2.0.7/slf4j-api-2.0.7.jar:$HOME/.m2/repository/ch/qos/logback/logback-classic/1.4.7/logback-classic-1.4.7.jar" \
    com.tenderaggregator.TenderAggregatorApplication
