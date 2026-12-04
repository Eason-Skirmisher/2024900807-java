Q1:
The link is the field private Customer customer in Order, with @ManyToOne. @JoinColumn(name = "customer_id") gives the name of the column. In Java there is no customerId field: there is an object, and JPA writes its id in the column.

Q2:
The app does not start: Schema validation: wrong column type encountered in column [status] in table [customer_order]; found [varchar (Types#VARCHAR)], but expecting [smallint (Types#TINYINT)]
NEW is easy to read in the table; 0 is a number and I must remember what it means. In Metabase a column with NEW and PAID is clear, and a new status does not move the old rows.

Q3:
The customer already exists in the database, so the client only sends its id. The service does findById(customerId): if the customer is not there it answers 400; if it is there it builds new Order(customer), puts NEW, and saves it.

Q4:
A foreign key is a column that must contain the id of an existing row of another table. If customer 99 does not exist, PostgreSQL refuses: insert or update on table "customer_order" violates foreign key constraint "customer_order_customer_id_fkey"; Detail: Key (customer_id)=(99) is not present in table "customer".