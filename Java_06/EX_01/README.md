Part A:
| Crash | Type | Message | Line |
|-------|------|---------|------|
| 1 | NumberFormatException | For input string: "12a" | Crash1.java:3 |
| 2 | ArrayIndexOutOfBoundsException | Index 2 out of bounds for length 2 | Crash2.java:4 |
| 3 | NullPointerException | Cannot invoke "String.length()" because "<local1>" is null | Crash3.java:4 |

Q1:
Because null is OK for String and all object types.
The compiler only checks the type. name is String, and String has length(). So the compiler thinks the code is right.
We only know if the variable has a real object when we run the code. null means there is no object. It will crash only when this line runs.
We can see wrong type in code, but we cannot see null early.

Q2:
It will not crash the program, but it hides the bug.
The caller cannot know: is it customer ordering 0, or is the input wrong?
We can throw IllegalArgumentException, return -1, or ask for input again.
For this homework, we use 0 as the question says. But in real shop code, I will throw an exception. Then checkout can show the right message.