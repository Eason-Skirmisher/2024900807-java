Q1:
If Customer has no equals and hashCode.
The output is Customers: 3. HashSet checks object address. We make two new Li Wei objects, so they are different. All three are saved.
We use equals to check if two customers are the same, like same email. hashCode puts them into the same group, then equals can run. After we write these two methods, output is 2.

Q2:
Add new Alipay class into the Map.
We do not change checkout code. Checkout only uses the PaymentMethod interface.
Map is Map<String, PaymentMethod>, so we can put any payment class inside it.
To add Alipay: make Alipay.java, and add one line in Main: methods.put("alipay", new Alipay());

Q3:
Main.java:13: 错误: 不兼容的类型: BankCard无法转换为WeChatPay
        methods.put("card", new BankCard(50));
                            ^
Main.java:14: 错误: 不兼容的类型: Map<String,WeChatPay>无法转换为Map<String,PaymentMethod>

Use Map<String, WeChatPay> instead of Map<String, PaymentMethod>
We get error. BankCard cannot turn into WeChatPay.
And Map<String, WeChatPay> is not Map<String, PaymentMethod>.
The type on the left tells what we can put in the map and where we can send it.
We write PaymentMethod, so the map can hold all payment ways and work with checkout.