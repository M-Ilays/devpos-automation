# DEVPOS Automation

Selenium + TestNG UI automation framework for the DevPOS/ERP application.

## Requirements

- Java 17
- Maven 3.8+
- Google Chrome
- Test data file at `src/test/resources/testdata/TestData.xlsx`

## Setup after clone

```powershell
copy src\test\resources\config.properties.example src\test\resources\config.properties
```

Edit `src/test/resources/config.properties` with your DevPOS URL and credentials. Do not commit that file.

Place your Excel workbook at:

```
src/test/resources/testdata/TestData.xlsx
```

## Quick Start

Run the data-driven suite (default):

```powershell
mvn test
```

Run the original login suite:

```powershell
mvn clean test -DsuiteXmlFile=testng.xml
```

## Configuration

### Run Non-Headless (Watch the Browser)

```powershell
mvn test -DsuiteXmlFile=testng.xml -Dselenium.headless=false
```

### Override Credentials

```powershell
mvn test -Dselenium.headless=false -Dapp.username="your@email.com" -Dapp.password="yourpass"
```

### Change Target URL

```powershell
mvn test -Dapp.url="http://your-server:port/login"
```

### Custom Selectors (if page structure changes)

```powershell
mvn test -Dapp.username.selector="input[name='user']" -Dapp.password.selector="#pass" -Dapp.submit.selector="button.login-btn"
```

### Change Success Verification

```powershell
mvn test -Dapp.success.urlContains="home"
```

## Test Report

After running tests, view detailed reports at:
- `target/surefire-reports/index.html` (HTML report)
- `target/surefire-reports/TestSuite.xml` (XML results)

## Current Test Details

- **Default suite**: `src/test/resources/testng-data-driven.xml`
- **Login suite**: `testng.xml`
- **Success check**: URL contains `dashboard`
- **Browser**: Chrome (visible by default; use `-Dselenium.headless=true` for CI)
- **Driver management**: Automatic via Selenium Manager

## Troubleshooting

### "Unable to find CDP implementation matching 141"
This warning is harmless—Selenium still works. It means your Chrome version (141) is newer than the bundled devtools. The test will still pass.

### "No such element" errors
The page structure may have changed. Run non-headless to inspect:
```powershell
mvn test -Dselenium.headless=false
```
Then update selectors using `-Dapp.username.selector=...` etc.

### Login fails but test passes
Check that credentials are correct and the success URL pattern matches your app.

## Next Steps

- Add more test cases (logout, invalid credentials, session timeout)
- Parameterize tests with TestNG data providers
- Add Page Object Model pattern
- Integrate with CI/CD pipeline
