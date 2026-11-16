Q1:
I run the tests before the rewrite to see that they are green.
Green means the loops work now.
After each rewrite I run them again. If one turns red, I broke something.
So the tests prove that the streams give the same result as the loops.

Q2:
"products.stream()" starts the chain from the list.
".filter(product -> product.price() < maxPrice)" keeps only the products under maxPrice. The lambda uses maxPrice, a parameter of the method.
".map(Product::name)" changes each product into its name. The result is a String.
".toList()" puts the names in a new list and returns it.

Q3:
I remove ".count()" from countUnder.

[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile (default-compile) on project shop: Compilation failure
[ERROR] /C:/Users/Lenovo/Desktop/2024900807_-java/Java_09/EX_01/src/main/java/com/shop/ProductReport.java:[15,20] 不兼容的类型: java.util.stream.Stream<com.shop.Product>无法转换为long

A stream with no end is a Stream object, not a value.
The method returns long, so Java refuses it.
The stream is lazy: nothing is computed before an end operation like count() or toList().

Q4:
Same: both take a list, keep some items and change them, in one expression. Both do not change the original list.
Different: Python writes it inside one [ ]. Java writes methods in a chain, and it is typed.
A Java stream is lazy: filter and map run only when the end operation comes. A Python comprehension builds the list immediately.