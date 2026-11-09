Q1:
I copy my Main of Java_05 and add "package com.shop;".

[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile (default-compile) on project shop: Compilation failure: Compilation failure: 
[ERROR] /C:/Users/Lenovo/Desktop/2024900807_-java/Java_07/EX_03/src/main/java/com/shop/Main.java:[9,40] 此处不允许使用 '空' 类型
[ERROR] /C:/Users/Lenovo/Desktop/2024900807_-java/Java_07/EX_03/src/main/java/com/shop/Main.java:[10,40] 此处不允许使用 '空' 类型
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

Because remove() does not return a boolean any more.
It throws an exception and returns nothing.
"System.out.println(stock.remove(...))" needs a value. void has no value.
So the old code breaks. I fix it with try and catch, like session 6.
Tests help here: when I change a method, the old tests tell me at once what broke.

Q2:
Yes, most tests fail. I put "static Stock stock = new Stock();" and delete the new Stock() in each test.
Then Tests run: 6, Failures: 4.

The tests share one stock, so each test sees the numbers of the tests before it.
"addingTwiceAddsUp" expected 15 but was 27 (12 + 12 + 3).
"newProductHasTheAddedQuantity" expected 12 but was 56.
The unknown product test is still green, because Pen is always 0.
So each test needs a new Stock. JUnit runs the tests in an order we do not control.

Q3:
Because it is a limit, not the normal case.
An unknown product must not crash and must not give a random number.
The answer must be 0. If someone changes the map later, this test turns red.
It also shows quantity() never returns null.