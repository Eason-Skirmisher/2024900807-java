Q1:
Main.java:4: 错误: 不兼容的类型: BankCard无法转换为WeChatPay
        checkout(new BankCard(5000), 75.0);
                 ^
Main.java:5: 错误: 不兼容的类型: BankCard无法转换为WeChatPay
        checkout(new BankCard(50), 75.0);
                 ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误

If we use WeChatPay as the parameter type of checkout, only WeChatPay can pass in. BankCard cannot be used, and the code cannot compile.
If we use PaymentMethod (interface), all payment types like WeChatPay and BankCard can work. We can add new payment ways later without changing checkout.

Q2:
Main.java:14: 错误: 找不到符号
        method.refund(10);
              ^
  符号:   方法 refund(int)
  位置: 类型为PaymentMethod的变量 method
1 个错误

We cannot call refund(10) here.
The variable method has type PaymentMethod. This interface only has pay(). refund() is in another interface Refundable.
The compiler does not know this object can refund. We need to change the type or use cast.

Q3:
BankCard.java:8: 错误: BankCard中的pay(double)无法实现PaymentMethod中的pay(double)
    boolean pay(double amount) {
            ^
  正在尝试分配更低的访问权限; 以前为public
1 个错误

We cannot remove public from BankCard.pay().
All methods in an interface are public. When we implement it, we cannot use weaker access.
If we remove public, it becomes package-private. It cannot match the public method from the interface, so we get a compile error.