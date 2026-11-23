Q1:
Whitelabel Error Page
This application has no explicit mapping for /error, so you are seeing this as a fallback.

Mon Nov 23 14:26:16 CST 2026
There was an unexpected error (type=Not Found, status=404).

The browser got 404 Not Found, with the "Whitelabel Error Page". The server is running, but no method answers the path "/": I wrote no "@GetMapping" for the root, so Spring Boot sends its fallback error.

Q2:
$ curl localhost:8080/info
{"name":"Bubble Tea Shop","city":"Xi'an","isOpen":true}

Spring Boot did it: the "Jackson" library, inside "spring-boot-starter-webmvc", turns the record into JSON. After the rename the key is "isOpen" and not "open", so an app that reads "open" breaks: it must read "isOpen". I put it back.

Q3:
$ curl localhost:8080/hello
    {"timestamp":"2026-11-23T06:53:15.504Z","status":404,"error":"Not Found","path":"/hello"}
 
Without "@RestController" the class is not a controller, so Spring does not register its "@GetMapping" methods, and no URL matches "/hello".

Q4:
A framework is a library that calls your code: you write the controllers, it runs them. Spring Boot gives the web server ("Tomcat" on port 8080), the JSON conversion ("Jackson") and the starters: one dependency, "spring-boot-starter-webmvc", brings all the libraries.