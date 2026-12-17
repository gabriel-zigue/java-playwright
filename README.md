# Java + Playwright practice

Maven + TestNG + Playwright, using the Page Object Model against https://www.saucedemo.com
(a demo shop made for test practice).

## Layout
```
src/test/java/com/practice/
├── base/BaseTest.java          # browser/context/page lifecycle
├── pages/                      # Page Objects: locators and actions
└── tests/                      # tests: steps and assertions
```

## Run
```bash
mvn test                                  # all tests, headless chromium
mvn test -Dheadless=false -DslowMo=300    # watch it run
mvn test -Dbrowser=firefox                # chromium | firefox | webkit
mvn test -Dtest=MyTest                    # a single class
mvn test -Dgroups=smoke                   # only tests in group "smoke"
```
The first run downloads the browsers automatically (~a few minutes).

## Debugging
- Traces for each test land in `test-results/*.zip` → drag one into https://trace.playwright.dev
- Codegen (record clicks → Java code):
  ```bash
  mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI \
    -Dexec.classpathScope=test -Dexec.args="codegen https://www.saucedemo.com"
  ```
- Inspector / step-through: `PWDEBUG=1 mvn test -Dtest=MyTest`

## Saucedemo users (password: `secret_sauce`)
`standard_user`, `locked_out_user`, `problem_user`, `performance_glitch_user`, `error_user`, `visual_user`

Extend `BaseTest` for new tests.
