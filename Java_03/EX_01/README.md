Q1:
error:
Main.java:5: 错误: price 在 Product 中是 private 访问控制
        cable.price = -3;
             ^
1 个错误

price is private, so it can only be used inside the Product class, and Main is another class, so the compiler refuses the line before the program runs.

Q2:
price is private because no code outside the class can put an impossible value in it: the only way in is setPrice, and setPrice refuses a negative price.

Q3:
No, the price is not refused: the object is created with -5. The check is only in setPrice. To fix it, the constructor must go through the same check: call this.setPrice(price) in the constructor instead of this.price = price.

Q4:
name: public, no special rule.
_price: just a convention: it means "do not touch", but Python still allows access.
__price: gets name-mangled. "obj.__price" fails outside the class, but you can still reach it using the changed name. It is only a hint, not real protection.
Java’s "private" blocks outside access at compile time, with no workaround.

Source: https://docs.python.org/3/tutorial/classes.html#private-variables