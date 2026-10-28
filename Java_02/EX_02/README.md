## 1. A new status "RETURNED" arrives: which lines must change?
We only need to change at most two places. Add one case in label before default: case "RETURNED" ->"Returned". We don’t touch canCancel. Returned orders can’t cancel, and this method already returns false for all status except NEW and PAID. main and normalize stay the same, they just call those methods.

## 2. Remove the default of the switch
Javac gives this error:
.\OrderStatus.java:11: 错误: switch 表达式不包含所有可能的输入值
        return switch(status) {
               ^
1 个错误

Switch expression has to return a String for every input. Compiler checks all cases are covered. If we delete default, compiler can’t make sure all cases are handled, so it fails to compile. If it ran, status like LOST would match nothing, and the switch has nothing to return.

## 3. Why does canCancel return a boolean, and not a String like "yes"?
This is a yes or no question. Boolean fits perfectly. We can write code like if (canCancel(s)) easily. If we use String "yes", we have to use .equals() every time. If we type "Yes" or "y" by mistake, the code breaks, and compiler won’t warn us.

## 4. Why does ("PAID" == "PAID") give true? What is the String pool?
These two string literals are the same object. Java stores string literals inside a table called String pool. When you write "PAID" twice, Java reuses the same object. So == returns true. This only works for literal strings. If you write new String("PAID"), it makes a new object. Then == will be false. That’s why we compare strings with equals().

Source: https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.10.5