Q1:
Schema validation: wrong column type encountered in column [type] in table [customer]; found [varchar (Types#VARCHAR)], but expecting [smallint (Types#TINYINT)]
In session 13 psql showed 0 for the type. Now it shows STUDENT. A word is easy to read, and if I add a new type the old rows keep their meaning.

Q2:
Schema validation: missing column [pricemfen] in table [drink]
JPA looks for the column pricemfen, not price_m_fen. Without @Column it uses the name of the field, and PostgreSQL writes it in small letters.

Q3:
The tables come from init.sql, so JPA must not change them: validate only checks that my classes match the tables. update would add columns that I do not want. create would delete the tables and build them from my classes, so the five drinks and the toppings would be lost.

Q4:
docker compose down -v stops and deletes the containers and the volumes. The database is in the volume bubbletea-data, so it is deleted too, and init.sql runs again at the next start. metabase-data is a folder on my computer, not a volume, so it stays. A volume is storage for the data of a container, outside the container.