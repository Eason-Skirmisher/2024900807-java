EX_01:

$ curl localhost:8080/drinks/D03
{"id":"D03","name":"Mango Fruit Tea","priceFen":1800}

$ curl -i localhost:8080/drinks/D99
HTTP/1.1 200 
Content-Length: 0
Date: Thu, 26 Nov 2026 14:15:08 GMT

after:

$ curl -i localhost:8080/drinks/D99
HTTP/1.1 404 
Content-Length: 0
Date: Thu, 26 Nov 2026 14:17:04 GMT

$ curl localhost:8080/drinks
[{"id":"D01","name":"Classic Milk Tea","priceFen":1400},{"id":"D02","name":"Taro Milk Tea","priceFen":1700},{"id":"D03","name":"Mango Fruit Tea","priceFen":1800},{"id":"D04","name":"Lemon Green Tea","priceFen":1200},{"id":"D05","name":"Strawberry Smoothie","priceFen":2200}]

Q1:
Step 4 gave 200 OK with an empty body: "menu.get" returned null and Spring sent 200. The app reads a success but gets no drink, so it cannot tell "not found" from "no answer" and may show a blank page.

Q2:
It knows the drink does not exist, from the code alone: 404. It can show "not found" without reading the body, and the body is empty.

Q3:
$ curl -i localhost:8080/drinks/d03
HTTP/1.1 404 
Content-Length: 0
Date: Thu, 26 Nov 2026 14:17:10 GMT

404. The key is "D03" with a big D, and a Map lookup is case sensitive: "d03" is another key, so it is not found.

Q4:
The path names one resource: "/drinks/D03" is the drink D03. The query string gives options or filters for a list: "/drinks?size=L" asks for the large drinks. The path for one thing, the query for a list or a choice.