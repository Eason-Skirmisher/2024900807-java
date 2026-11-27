Q1:
Hibernate: insert into customer (name,type) values (?,?)
Hibernate (JPA) writes this SQL from my Customer class. Hibernate also created the table customer at startup, because of ddl-auto=update.

Q2:
No class of mine implements it. Spring Data JPA builds the implementation at runtime from my interface, and Spring gives it to CustomerService.

Q3:
The data is in PostgreSQL: the bubbletea database of the bubbletea-db container, on the volume bubbletea-dev-data. It is not in the Java memory, so stopping the API does not remove it.

Q4:
ORM = Object-Relational Mapping: it maps Java classes to tables and Java objects to rows. In my project it is JPA/Hibernate: Customer is the table customer, and save() becomes INSERT.