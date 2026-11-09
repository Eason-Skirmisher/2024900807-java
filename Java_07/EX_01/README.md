Q1:
"test" scope means this library only works for tests.
We use it to compile and run tests. It does not run our main program, and it will not go into the final jar file. People who use our jar do not get JUnit.

I run "jar tf target/shop-1.0.jar" to check the jar.
It only has Discount.class and manifest. DiscountTest is not inside.
Test classes go to target/test-classes. They are never packaged into jar.

Q2:
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   DiscountTest.tenPercentOff:9 expected: <90.0> but was: <110.0>
[INFO] 
[ERROR] Tests run: 2, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE

DiscountTest.tenPercentOff:9: tells us where the test fails. It is the assertEquals line.
expected:90.0 but was:110.0: tells us the bug.
My code adds 10% instead of subtracting it. 100 becomes 110.
The test name alone cannot tell the mistake. We need expected and real values.

Q3:
Maven uses default rules, not rules we write.
It knows the folders: src/main/java and src/test/java.
It knows the order: compile → test → package. It has plugins ready.
We only write project info in pom.xml: project id, Java version and libraries.

C++ is different. There is no standard.
We need to list source files, write compile commands and install libraries by ourselves. We write these rules in Makefile.

Q4:
groupId: org.junit.jupiter. It is the group that makes this library.
artifactId: junit-jupiter. It is the library name. It includes api, engine and params together.
version: 5.10.2. This is not the newest version.
We use this fixed version for homework. All students have the same environment.