EX_01: tests of the shop rules

Q1: PriceRulesTest calls PriceRules.priceLFen, a static method with a switch. OrderTest calls pay() and cancel() on an order made with new. No test starts Spring and no test reads the database. To make it true I moved the pay rule into Order.pay(): the rule is now a method of the order, so a test can call it without a service or a repository.

Q2: I changed + 400 to + 40 and ran "mvn test". The line was "org.opentest4j.AssertionFailedError: expected: <2200> but was: <1840>" in PriceRulesTest.sizeLOfAFruitTeaCosts400More. When it is green, the test proves that the L price of a fruit tea is exactly the M price plus 400 fen. A change to the rule cannot pass silently. I put + 400 back.

Q3: I stopped the database. PriceRulesTest (3 tests) and OrderTest (4 tests) passed: they never start Spring. BubbleteaApiApplicationTests failed with "java.lang.IllegalStateException: Failed to load ApplicationContext for [com.bubbletea.BubbleteaApiApplicationTests]" and "Caused by: org.postgresql.util.PSQLException: Connection to localhost:5432 refused." It starts the whole app, so it needs the database. I started the database again.

Q4: A unit test tests one small piece alone, without Spring and without a database. An integration test starts the whole application and its parts together. BubbleteaApiApplicationTests is the integration test; the seven others are unit tests.

How to run: mvn test, with the database up (init.sql). Then mvn spring-boot:run and send requests.http.
