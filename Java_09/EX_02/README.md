Q1:
It tells the caller that the product may be missing.
The type Optional<Product> forces the caller to open the box: isPresent(), orElse(), orElseThrow().
With a Product return type, the caller can forget the null check and get a NullPointerException.

Q2:
I call "foundPhone.orElseThrow()".

Exception in thread "main" java.util.NoSuchElementException: No value present
        at java.base/java.util.Optional.orElseThrow(Optional.java:377)
        at com.shop.Main.main(Main.java:23)

An exception is better when "not found" is an error, not a normal case.
For an id sent by the client, the product must exist: a default value would hide a real bug.
orElse is better when a default makes sense, like printing "not found" on a page.

Q3:
On a stream, map changes every element and gives a new stream with the changed elements.
On an Optional, map changes the value inside the box if it is there, and keeps an empty box if not.
In both cases: change the content, keep the container.

Q4:
null was invented by Tony Hoare in 1965, and he called it his billion-dollar mistake.
null is not a value of any type. It passes the type check and breaks later, far from the cause.
So programmers add null checks everywhere and still forget some.
Optional makes the possible absence visible in the type.