Q1:
e is Employee type. But Java run Intern’s pay().
Variable type only tell what method we can use.
At run time, Java look at the real object.
The real object is Intern, so use Intern pay().
This is polymorphism. One loop can run different pay().

Q2:
pay(double rate) in Intern is overload, not override.
Same name, but different parameters.
The loop call pay() with no parameter.
So it still use old 60% rule.
We need write wang.pay(0.8) to use this new method.

Q3:
Main.java:8: 错误: 不兼容的类型: Employee无法转换为Manager
        Manager m = new Employee("Li Wei", 8000);
                    ^
1 个错误

Manager m = new Employee(...) get error.
Employee is not a Manager. It has no bonus.
But Employee e = new Manager(...) is OK.
Manager is a kind of Employee.
Child can go to parent, parent cannot go to child directly.
