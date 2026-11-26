EX_02:
1 POST /customers {"name": "Chen Jie", "type": "STUDENT"} -> 201, id 4
2 POST /customers {"name": "", "type": "REGULAR"} -> 400
3 PUT /customers/1 {"name": "Li Wei", "type": "REGULAR"} -> 200, Li Wei is REGULAR
4 DELETE /customers/2 -> 204
5 DELETE /customers/2 again -> 404
6 GET /customers -> 200, customers 1, 3 and 4

Q1:
201 says a new thing was created; 200 would mean "here is the result" of a read. The client finds the id in the body of the answer: "id": 4.

Q2:

$ curl -i -X POST localhost:8080/customers -H "Content-Type: application/json" -d '{"name": "Test", "type": "TEACHER"}'
HTTP/1.1 400 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 26 Nov 2026 14:32:28 GMT
Connection: close

400. Spring refused it, before my "isValid": the JSON has "TEACHER", Jackson cannot turn it into a CustomerType, so the body is not read and my method does not run.

Q3:
Chen Jie is gone. The customers are in a Map in memory: a new server makes a new controller with only the three customers of the constructor, and the requests of the old run are lost.

Q4:
Idempotent means: send the same request again, the server ends in the same state. GET, PUT and DELETE are idempotent. POST is not: two POSTs create two customers, ids 4 and 5.