EX_03: the Bubble & Co frontend

Q1: The 404 comes from Spring, not from ApiErrorHandler. No method of my controllers matches POST /api/orders/1/cups, so before my code runs Spring writes its own JSON: {"timestamp":"...","status":404,"error":"Not Found","path":"/api/orders/1/cups"}. The page shows HTTP_404 because that JSON has no "error" code like UNKNOWN_ORDER. My handler only catches the exceptions of my own code.

Q2: The page only shows what the API says: it sends the drink ids and displays priceLFen and my messages. If the page computed the price, a customer could press F12, change the price or the total, and pay less. The browser can lie, so the prices and the rules must stay in the API.

Q3: The method name is the query: SELECT * FROM drink ORDER BY price_m_fen ASC. With findAllByOrderByPriceMAsc the app fails at startup with "Caused by: org.springframework.data.repository.query.QueryCreationException: Cannot create query for method [DrinkRepository.findAllByOrderByPriceMAsc()]; No property 'priceM' found for type 'Drink'". Spring Data reads the name and needs a property priceMAsc, which does not exist. I put the name back.

Q4: OPTIONS is the preflight request. Before a cross-origin POST with JSON, the browser asks the API which origin, method and headers it accepts. GET /api/drinks is a simple request, so the browser sends it directly and only checks Access-Control-Allow-Origin.

How to run: start the database and the API (mvn spring-boot:run), then in frontend/ run "jwebserver -p 5500" and open http://localhost:5500.
