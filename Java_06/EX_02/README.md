Q1:
If I compile without them, I get two errors:

Main.java:4: 错误: 未报告的异常错误OutOfStockException; 必须对其进行捕获或声明以便抛出
            mouse.remove(5);
                        ^
Main.java:5: 错误: 未报告的异常错误OutOfStockException; 必须对其进行捕获或声明以便抛出
            mouse.remove(20);
                        ^
2 个错误

It says unreported exception OutOfStockException. I must catch it or add throws.
The remove method has throws OutOfStockException. So all code that calls remove needs to handle the exception.
I add try and catch back.

Q2:
Because the second remove(20) throws an exception.
When exception happens, Java goes right to catch.
The rest code inside try will not run, including that println.
The code after try-catch still runs, because it is outside.

Q3:
Print words can be ignored easily.
Before, setPrice only prints "Price cannot be negative". The program keeps running.
The caller does not need to do anything. It may think everything is OK.
If we use throw, the caller must catch or add throws.
It cannot run on like nothing wrong.
Both ways check the rule. The difference is who must see the error.