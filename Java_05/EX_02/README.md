Q1:
I use "get(product)" instead of "getOrDefault".
I get an error:

Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "java.util.Map.get(Object)" is null
        at Stock.quantity(Stock.java:11)
        at Main.main(Main.java:9)

If "Pen" is not in the map, "get()" returns null.
The method returns int. Java tries to turn null into int, so it breaks.
"getOrDefault" returns 0 when there is no product. No null, no error. I use it again.

Q2:
I change TreeMap to HashMap.
The print list is not sorted.
On my computer, it shows "USB cable: 40" before "Mouse: 10".
HashMap does not keep order. Its order comes from hash. It may change when I add new things.
TreeMap sorts keys. We need sorted order for the stock report.

Q3:
I call "remove("Mouse", -5)".
We have 10 mice. After this, stock becomes 15.
10 < -5 is false, so the code runs "10 - (-5) = 15".
This is wrong. Remove should not add stock.
I add a check:

 if (qty <= 0) {
        return false;
    }

Now "remove("Mouse", -5)" returns false, stock stays 10.