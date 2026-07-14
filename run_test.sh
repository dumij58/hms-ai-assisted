#!/bin/bash

# HMS Test Script - Automated demonstration of system features

echo "=========================================="
echo "Hospital Management System - Test Script"
echo "=========================================="
echo ""

# Create test input file for automated testing
TEST_INPUT="test_input.txt"

cat > "$TEST_INPUT" << 'TESTEOF'
1
admin@hms.com
admin123
1
4
5
TESTEOF

echo "Test 1: Admin Login and View Report"
echo "-----------------------------------"
cd src
java HMSApplication < ../$TEST_INPUT

# Clean up
rm ../$TEST_INPUT

echo ""
echo "=========================================="
echo "Test Completed!"
echo "=========================================="
echo ""
echo "To run the application interactively, use:"
echo "  cd src"
echo "  java HMSApplication"
