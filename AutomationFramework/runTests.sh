#!/bin/bash

# Yatra Automation Framework Test Runner Script

echo "=========================================="
echo "Yatra Automation Framework Test Runner"
echo "=========================================="

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed or not in PATH"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    exit 1
fi

echo "Java version:"
java -version

echo ""
echo "Maven version:"
mvn -version

echo ""
echo "=========================================="
echo "Running Tests..."
echo "=========================================="

# Run tests with Maven
mvn clean test

echo ""
echo "=========================================="
echo "Test Execution Completed!"
echo "=========================================="

echo ""
echo "Reports generated:"
echo "- Extent Reports: test-output/ExtentReports/"
echo "- Logs: test-output/logs/"
echo "- Screenshots: test-output/screenshots/"

echo ""
echo "To view the Extent Report, open the HTML file in test-output/ExtentReports/"
