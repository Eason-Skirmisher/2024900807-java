Q1:
"totalOfTheCart" found the bug.

[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   CartTest.totalOfTheCart:36 expected: <63.5> but was: <29.5>
[INFO] 
[ERROR] Tests run: 5, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] --------------------

total() adds the price of each product only one time.
It forgets to multiply by quantity.
My cart has 2 x 25.0 and 3 x 4.5. Real total is 63.5, but the code gives 29.5.
The other tests check itemCount, or the empty cart.
They never use a price with quantity more than 1. So they pass.

Q2:
No, it does not find the bug.
With quantity 1, price * 1 is the same as price.
The buggy total() gives the same number, so the test is green.
My total test uses 2 and 3, so the error shows up.

Q3:
It protects the rule of add().
A quantity of 0 or less must be stopped.
If someone changes add() later, this test turns red and tells us.
It also proves the method really throws the exception, not just returns 0.

Q4:
I would print the total and check it by hand.
With 3 products it is OK.
In a project with 100 classes, I cannot check everything by hand. I will forget things.
Tests check it again in one second after every change.