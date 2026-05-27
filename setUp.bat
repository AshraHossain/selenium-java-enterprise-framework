@echo off

set PROJECT_NAME=selenium-java-enterprise-framework

echo Creating project %PROJECT_NAME%

mkdir %PROJECT_NAME%
cd %PROJECT_NAME%

:: Root files
type nul > README.md
type nul > pom.xml
type nul > testng.xml
type nul > .gitignore

:: GitHub Actions
mkdir .github
mkdir .github\workflows
type nul > .github\workflows\selenium-tests.yml

:: Main source structure
mkdir src
mkdir src\main
mkdir src\main\java
mkdir src\main\java\framework

mkdir src\main\java\framework\base
mkdir src\main\java\framework\config
mkdir src\main\java\framework\driver
mkdir src\main\java\framework\listeners
mkdir src\main\java\framework\pages
mkdir src\main\java\framework\utils
mkdir src\main\java\framework\reports

:: Test source structure
mkdir src\test
mkdir src\test\java
mkdir src\test\java\tests

mkdir src\test\java\tests\smoke
mkdir src\test\java\tests\regression
mkdir src\test\java\tests\data

:: Resources
mkdir src\main\resources
mkdir src\test\resources
mkdir src\test\resources\testdata

:: Resource files
type nul > src\main\resources\config.properties
type nul > src\main\resources\log4j2.xml

:: Java classes
type nul > src\main\java\framework\base\BaseTest.java
type nul > src\main\java\framework\config\ConfigReader.java
type nul > src\main\java\framework\driver\DriverFactory.java

type nul > src\main\java\framework\listeners\TestListener.java
type nul > src\main\java\framework\listeners\RetryAnalyzer.java

type nul > src\main\java\framework\pages\LoginPage.java

type nul > src\main\java\framework\utils\ScreenshotUtil.java
type nul > src\main\java\framework\utils\WaitUtil.java

type nul > src\main\java\framework\reports\AllureManager.java

:: Test classes
type nul > src\test\java\tests\smoke\LoginTest.java
type nul > src\test\java\tests\regression\SampleRegressionTest.java

:: Test data
type nul > src\test\resources\testdata\login-data.json

echo =====================================
echo Project structure created successfully!
echo =====================================

pause