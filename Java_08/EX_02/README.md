Q1:
I write "OrderStatus s = OrderStatus.Paid;" in Main.

[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile (default-compile) on project shop: Compilation failure
[ERROR] /C:/Users/Lenovo/Desktop/2024900807_-java/Java_08/EX_02/src/main/java/com/shop/Main.java:[5,36] 找不到符号
[ERROR]   符号:   变量 Paid
[ERROR]   位置: 类 com.shop.OrderStatus

(English: cannot find symbol, variable Paid)
Enum names are case sensitive. The constant is PAID, not Paid.
In session 2 the status was a String. "LOST" compiled and gave "Unknown status" only when the program ran.
With an enum, a typo stops at compile time. I think the enum is safer. The mistake shows up before the customer sees it.

Q2:
I add RETURNED to the enum.
[ERROR] .../StatusService.java:[6,16] switch 表达式不包含所有可能的输入值
[ERROR] .../StatusService.java:[20,16] switch 表达式不包含所有可能的输入值
2 errors

(English: the switch expression does not cover all possible input values)
This is good news. The compiler shows me every place that must handle the new status.
With String, nothing breaks. The new status just falls into the wrong branch at run time.

Q3:
For an enum, each constant is created only once by Java.
So two variables with PAID point to the same object, and "==" is correct.
For String, we can have many objects with the same text, so "==" compares references and we need "equals".

Q4:
"ordinal()" gives the position: NEW is 0, PAID is 1, SHIPPED is 2, and so on.
"OrderStatus.valueOf("PAID")" gives the constant PAID. A wrong name throws IllegalArgumentException.
ordinal() is dangerous in a database because the number depends on the order of the constants.
If I add or move a constant later, old rows change meaning without any error.
So I save the name, not the number.