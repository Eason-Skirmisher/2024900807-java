Q1:
This line is in finally block.
finally always runs, no matter what happens.
It runs when pay() succeeds, or throws PaymentFailedException, or IllegalArgumentException.
We call checkout three times. Each one runs try/catch/finally, so each closes the receipt.
Like a real shop: every try to pay makes one receipt, even if payment fails.

Q2:
javac gives two errors.

Main.java:13: 错误: 在相应的 try 语句主体中不能抛出异常错误PaymentFailedException
        } catch (PaymentFailedException e) {
          ^
Wallet.java:9: 错误: Wallet中的pay(double)无法实现PaymentMethod中的pay(double)
    public void pay(double amount) throws PaymentFailedException {
                ^
  被覆盖的方法未抛出PaymentFailedException
2 个错误

Interface is the rule for callers. checkout uses PaymentMethod interface.
It can only catch exceptions declared in the interface.
If the class can add new checked exceptions, the old code will break.
So the interface sets the checked exceptions.
The class can throw fewer exceptions, but cannot add more.

Q3:
It can compile, but it catches all exceptions.
It catches payment error, wrong amount, and also bugs like NullPointerException.
All errors show the same message. We cannot find the real problem.
If we use two separate catch blocks, we can show different messages.
One for payment fail, one for bad amount.
Real code bugs will not be hidden.
Our homework rule: catch exact exception type, do not catch Exception.