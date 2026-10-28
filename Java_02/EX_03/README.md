## 1. Why does bestMonth use a classic for loop, and not a for-each loop?

Because the answer is a position, not a value. for (double s : sales) gives me the value
of each month but not its index, so I could not say that 1610.5 is month 5. The classic
for keeps i, so I can remember the index of the best month so far and return it.

## 2. average(new double[0]): what does it print, and why?

It prints NaN. The total of an empty array is 0.0 and sales.length is 0, so average
computes 0.0 / 0. For double, a division by zero does not throw an exception: it gives
NaN (not a number). With int on both sides it would throw an ArithmeticException
instead.

## 3. sales[6]

Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
        at SalesReport.main(SalesReport.java:11)

The name means: an index is out of the bounds of the array. My array has 6 values, so
the valid indexes are 0 to 5; index 6 does not exist. The compiler cannot know the
length at compile time, so the program stops at run time with this exception instead of
returning a wrong value.

Source: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ArrayIndexOutOfBoundsException.html

## 4. An array cannot grow: what does Java use for a list that grows?

A List, most often ArrayList (java.util.ArrayList). It grows when I add, and I do not
fix a size when I create it:

ArrayList<Double> sales = new ArrayList<>();
sales.add(1200.0);
sales.add(950.5);
System.out.println(sales.size());   // 2

get(i) reads an element like an array, and size() replaces length.

Source: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html