Q1:
Java writes the constructor, the getters "name()" and "price()", "equals", "hashCode" and "toString".
The test "sameValuesAreEqual" proves that equals is there.
Two new Product with the same values are equal.

Q2:
I write "this.price = price;" in the compact constructor.

[ERROR] COMPILATION ERROR :
[ERROR] /C:/Users/Lenovo/Desktop/2024900807_-java/Java_08/EX_01/src/main/java/com/shop/Product.java:[5,13] 无法为 final 变量 price 分配值
[INFO] BUILD FAILURE

Because the fields of a record are final.
In a compact constructor Java saves the values by itself, after my check.
So "this.price = price" is useless, and Java refuses it.

Q3:
Yes, the result is the same.
"Product::price" is the short form of the lambda "product -> product.price()".
The lambda says: take a product and call price(). "::" says the same with fewer words.
Comparator.comparing uses this function to compare the two prices.

Q4:
No. A record cannot extend another class.
Every record already extends "java.lang.Record", and Java allows one parent only.
A record can still implement interfaces. If I need inheritance, I use a normal class.
