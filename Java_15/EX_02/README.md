EX_02: one JSON for every error

Q1: I call GET /api/customers/99. CustomerService.findById calls findCustomer. findCustomer finds nothing and throws NotFoundException("UNKNOWN_CUSTOMER", "Customer 99 does not exist"). The controller does not catch it. The exception goes up to ApiErrorHandler.notFound, which writes {"status":404,"error":"UNKNOWN_CUSTOMER","message":"Customer 99 does not exist"}. For GET /api/orders?status=DONE the JSON is not mine. It is Spring's {"timestamp":...,"status":400,"error":"Bad Request","path":"/api/orders"}. The terminal shows "MethodArgumentTypeMismatchException ... for value [DONE]". Spring converts the parameter before the controller runs, and my handler does not catch that exception.

Q2: I put Integer.parseInt("oops") at the start of pay. The client got 500 with Spring's default JSON. The terminal showed "NumberFormatException: For input string: "oops"" and the line in OrderService.pay. My handler does not catch that exception. A programming error becomes a 500, which is right. I removed the line after the test.

Q3: Every error has the same three fields. So the frontend has one parser and one error box. It reads "error" first, because that code is stable and testable. Then it reads "message", the English sentence for the user. We can change the message without breaking the client.

Q4: 4xx means the client sent a bad request and can fix it. 5xx means the server has a bug and the client cannot help. 409 means the request conflicts with the current state. Paying an order that is already PAID is such a conflict, but this exercise returns 400 INVALID_STATE for it.

How to run: mvn spring-boot:run, then send requests.http. The database must be up and its tables created (init.sql).