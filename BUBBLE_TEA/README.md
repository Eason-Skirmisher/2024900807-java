BUBBLE_TEA - Project 1

How to run

mvn clean package
java -cp target/bubbletea-1.0.jar com.bubbletea.Main

The program reads commands on the standard input, one command per line.
To run the given scenario:

java -cp target/bubbletea-1.0.jar com.bubbletea.Main < scenario.txt

The "<" redirection does not work in PowerShell, so if you use it:

Get-Content scenario.txt | java -cp target/bubbletea-1.0.jar com.bubbletea.Main

mvn test runs ScenarioTest, and my six tests in CupTest and ShopServiceTest.

My design

Main: only starts the console.
Console (ui): reads the commands, calls the service and prints the result or the ERROR line.
CommandReader (ui): given file, reads a line and cuts it into words.
ShopService (service): customers, orders, menu, payments, cancellations and the report.
IngredientVault (service): the stock, in a TreeMap; drainFor removes the ingredients of one order, all or nothing.
Promotion (service): interface of a promotion: name, appliesTo and discountFen.
StudentPromotion (service): 10 per cent for students.
DuoPromotion (service): half of the cheapest cup, from two cups.
BigOrderPromotion (service): 15.00 less from 100.00.
Drink (model): a drink with its id, name, price and recipe; the kind changes the size extra, the ice and the topping limit.
FruitTea (model): bigger size extra, no hot ice.
Smoothie (model): only normal ice, one topping.
Cup (model): a record with drink, size, ice and toppings; checks the options and computes the price.
Customer (model): id, name and type.
Order (model): the cups, the status, the total and the promotion; a paid order does not change.
Ingredient (model): the six ingredients of the recipes.
Size (model): M and L.
Ice (model): HOT, NONE, LESS, NORMAL.
Topping (model): PEARL, COCONUT, PUDDING, REDBEAN, with their price.
CustomerType (model): STUDENT and REGULAR.
Status (model): NEW, PAID, CANCELLED.
BrewingException (model): the error of the shop; its message is the error code.

Q1: 0.1 + 0.2 gives 0.30000000000000004, not 0.3. A double cannot store 0.1 and 0.2 exactly, so the small error is there from the start and it adds up. Money is int fen, so every price is a whole number and the sums are exact. 1235 / 2 gives 617: DUO on a 12.35 cup gives 617 fen = 6.17. The half fen is lost, because int division keeps only the whole part; the subject says it is correct.

Q2: IngredientVault.java:28-37, method drainFor. The first loop (lines 29-33) checks all the ingredients and throws OUT_OF_STOCK before anything changes. The second loop (lines 34-36) removes them only after that: the stock is all or nothing. My test stockDoesNotChangeWhenNotEnough (ShopServiceTest.java:29-41) pays three big smoothies that need 540 strawberries (300 in stock), and checks that the stock map is the same before and after the error.

Q3: I added HotCoffee extends Drink: sizeExtraFen returns 200, allowsIce accepts only HOT, maxToppings returns 0. I added one line in the ShopService constructor for D06 Hot Latte 1500 with MILK 150. Only two files changed: the new HotCoffee.java and ShopService.java with its import.
No, the payment code did not change: pay() calls the drink methods (priceFen, recipeFor) and Java runs the HotCoffee versions. That is polymorphism, so a new kind of drink needs no if in the payment. I removed HotCoffee and D06 after the test.

Q4: Only the ui package changes: Console and CommandReader go away and the web layer reads the request and writes the answer. The model and the service stay the same. If the service printed, the text would go to the server console and not into the HTTP response: the website could not show it, and my tests could not check it. The service returns values or throws BrewingException, and only the ui prints.
