Q1:


***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 0 of constructor in com.bubbletea.CustomerController required a bean of type 'com.bubbletea.CustomerService' that could not be found.

I removed @Service and started the app. It did not start. The important line:
"Parameter 0 of constructor in com.bubbletea.CustomerController required a bean of type 'com.bubbletea.CustomerService' that could not be found."
Spring does not create a CustomerService, so it cannot give one to my controller. I put @Service back.

Q2:
Spring creates it. It finds @Service at startup, makes one CustomerService, and calls my controller constructor with it. I never write new CustomerService().

Q3:
XML instead of JSON: only CustomerController changes, because it is the HTTP layer. Customers in a database: only the repository changes; the service keeps the rules and the controller does not move.

Q4:
Dependency injection means a class asks for what it needs, and something else gives it. Like a restaurant: I ask the waiter, the kitchen gives the dish, I do not cook. Here the controller asks for CustomerService in its constructor, and Spring gives it.