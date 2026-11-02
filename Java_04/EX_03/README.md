Q1:
toString() and total() are only in Product.
But the real object is HeavyProduct.
total() call deliveryCost(), run HeavyProduct’s version.
So we get 345.0.
Product set print format, real object decide delivery cost.

Q2:
deliveryCost(int extra) is overload, not override.
It has int parameter.
total() call no-arg deliveryCost(), so new method never run.
If we add @Override, compiler give error:
HeavyProduct.java:9: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
1 个错误
Parent Product has no deliveryCost with int argument.

Q3:
public class FragileProduct extends Product {
    public FragileProduct(String name, double price) {
        super(name, price);
    }
    @Override
    public double deliveryCost() {
        return super.deliveryCost() + 10;
    }
}
We make new FragileProduct class extend Product.
We only write this new file.
No need change Product and cart loop.
They already call deliveryCost().
We only change main when we add fragile product.
