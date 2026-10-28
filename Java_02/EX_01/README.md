## 1. Why does finalPrice call the two other methods?

Because withVat and discountRate are our rules. finalPrice just uses them in order.
If I copy the code, the VAT number will be in two places. When VAT changes, I only need to change withVat.
If I copy code everywhere, I may forget to change some of them.

## 2. 7 / 2 and 7 / 2.0

They give 3 and 3.5.
7 / 2: both are int. Java uses integer division, cuts the decimal part.
7 / 2.0: 2.0 is double. So we get a decimal result.
No error. The type of numbers decides how to calculate.

## 3. Primitive types and String

int, double, boolean are primitive types.
They are not objects, store value directly, have no methods, can not be null.
String is a class. A String variable points to an object.
It has methods like length(). So name.length() works, but quantity.length() can not.

Source: https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html

## 4. Why banks do not use double for money

double has small precision problems. 0.1 + 0.2 is not exactly 0.3.
After many calculations, the small error becomes real money difference.
Banks use BigDecimal, or store money as integer cents.

Source: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html

## 5. What does static mean, and why must main be static?

static means this method belongs to the class, not an object.
We can call it without new an object.
JVM runs main to start the program. At that time, no object exists yet.
So main has to be static.

Source: https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-5.html