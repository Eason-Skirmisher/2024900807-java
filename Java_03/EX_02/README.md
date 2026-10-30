Q1:
If we have setBalance, anyone can set balance to any number. We can make fake money easily, no rules run. Without it, we only change balance by deposit and withdraw. These two methods check the number. The class protects its own data.

Q2:
Before fix, it returns true. Balance 70 becomes 120. Because minus number here adds money. We take out negative money = add money.
We add one check at the start: if amount <= 0, return false.
Now withdraw(-50) returns false, balance stays 70.

Q3:
Encapsulation puts data and its rules in one object, and hide data from outside.
In BankAccount, balance is private. We cannot change it directly outside.
We only use deposit and withdraw. They stop bad numbers. The object controls its own data.
Source: https://docs.oracle.com/javase/tutorial/java/JavaOO/accesscontrol.html