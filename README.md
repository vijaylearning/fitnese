# FitNesse Test Example

This is a simple demonstration of FitNesse testing framework using a basic calculator example.

## Project Structure

```
fitnesse/
├── fitnesse-standalone.jar
├── src/
│   └── test/
│       └── java/
│           └── Calculator.java
└── FitNesseRoot/
    └── TestSuite/
        └── SimpleTest.wiki
```

## Setup Instructions

1. Ensure you have Java installed on your system
2. Download the FitNesse standalone jar (already included in this project)
3. Place your test fixtures in the `src/test/java` directory
4. Create your test pages in the `FitNesseRoot/TestSuite` directory

## Running Tests

1. Start the FitNesse server:
   ```
   java -jar fitnesse-standalone.jar -p 8080
   ```

2. Open your web browser and navigate to:
   ```
   http://localhost:8080/TestSuite.SimpleTest
   ```

3. Click the "Test" button to run the tests

## Test Scenario: Simple Addition

This example demonstrates a simple calculator that can perform addition using a text-based format.

### Test Fixture (Calculator.java)
- The `Calculator` class provides an `add` method
- Input format: "X plus Y" (e.g., "2 plus 2")
- Returns the sum of the two numbers

### Test Cases (SimpleTest.wiki)
The test verifies two addition scenarios:
1. 2 plus 2 = 4
2. 3 plus 3 = 6

### Test Page Format
```
!contents -R2 -g -p -f -h

!1 Test Simple Addition

!path src/test/java

!|Script|Calculator|
|check|add|2 plus 2|4|
|check|add|3 plus 3|6|

!define TEST_SYSTEM {slim}
```

## Understanding the Test

- The test uses FitNesse's Slim test system
- Each row in the test table represents a test case
- The `check` keyword verifies that the method returns the expected value
- The path statement ensures FitNesse can find the test fixtures

## Expected Results

When the tests run successfully, you should see:
- Green checkmarks (✓) for passing tests
- The actual results matching the expected values (4 and 6)