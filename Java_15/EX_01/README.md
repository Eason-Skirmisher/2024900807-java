EX_01: DTOs and validation

Q1: In Java_14 the order JSON had the whole customer. Now it has only customerId. We do not send the entity because the entity follows the database. The customer has orders, the orders have cups, and one GET could load everything. The client would also see columns we never promised. And we could not change the table without breaking the client.

Q2: I removed @Valid from createCustomer. I restarted and sent {"name":"","type":"STUDENT"}. The code was 201 and psql "select * from customer;" showed the row with an empty name. @Valid makes Spring check the record before the method runs. Then the answer is 400 and the bad row never reaches the database. I put @Valid back.

Q3: DrinkResponse has the same fields as Drink today. But the entity follows the table and the DTO follows the JSON contract. When I add a stock column to drink, the API shows it only if I add it to the DTO. I can also rename or hide a column without changing what the frontend reads.

Q4: DTO means Data Transfer Object. It is the small record that carries data between the API and the client. I also used @NotBlank for the empty name and @NotNull for a missing customerId. For type it is the same: an enum is null when the field is absent.

How to run: mvn spring-boot:run, then send requests.http. The database must be up and its tables created (init.sql).