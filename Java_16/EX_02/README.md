EX_02: the page, the CORS error and the fix

Q1: The browser blocked the answer, not my API: REST Client got 200 and the JSON. The page uses fetch, and the browser checks the response headers. Without Access-Control-Allow-Origin the browser hides the answer from my code. The red message was "Access to fetch at 'http://localhost:8080/api/drinks' from origin 'http://localhost:5500' has been blocked by CORS policy: No 'Access-Control-Allow-Origin' header is present on the requested resource." REST Client is not a browser, so it does not apply this rule.

Q2: The two origins are http://localhost:8080, the API, and http://localhost:5500, the page. Only the port is different. An origin is the scheme, the host and the port together.

Q3: I changed the two 5500 to 5501 and restarted the API. The page broke again, because the API now allows another origin than the page. So allowedOrigins is an exact list of the pages that may read the answer; it is not a wildcard. I put 5500 back.

Q4: The browser blocks a page that reads another origin to protect my cookies and my session on other sites. Without this rule, a bad page could call my bank API with my session, read the answer and send it to its own server.

How to run: start the database and the API (mvn spring-boot:run), then in frontend/ run "jwebserver -p 5500" and open http://localhost:5500/menu.html. Send requests.http with REST Client.
