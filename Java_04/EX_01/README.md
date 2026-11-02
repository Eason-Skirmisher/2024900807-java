 Q1: 
    ...
    at Manager.pay(Manager.java:11)
    at Manager.pay(Manager.java:11)
    at Manager.pay(Manager.java:11)
    at Manager.pay(Manager.java:11)
    at Manager.pay(Manager.java:11)
    at Manager.pay(Manager.java:11)
    at Manager.pay(Manager.java:11)
    ...

If I do not use super in Manager.pay(), code can compile.
But when run, it gets StackOverflowError.
Because pay() call itself again and again.
super.pay() is how we call parent’s pay method.

Q2:

Manager can use getName(), even we do not write it in Manager.
Because Manager inherit methods from Employee.
Manager cannot read private name and salary directly.
But it can use public methods from parent.

Q3:
Manager.java:4: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
    public Manager(String name, double salary, double bonus) {
                                                             ^
  需要: String,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
1 个错误

If I delete super(name, salary), it will show error.
Java will auto add super() (no arguments).
But Employee has no no-arg constructor.
Child constructor need super(...) to build parent part first.