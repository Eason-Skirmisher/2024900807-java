EX_01: curl and REST Client

GET https://dummyjson.com/products/1
status code: 200
content-type: application/json; charset=utf-8
title: Essence Mascara Lash Princess
price: 9.99

GET https://dummyjson.com/products/9999
code: 404
body: {"message":"Product with id '9999' not found"}

POST https://dummyjson.com/products/add
code: 201
id: 195
body: {"id":195,"title":"Taro Milk Tea","price":17}

Q1: The body explains the error: a code and a message, in a format the app can read. My app can show "Product with id '9999' not found" to the user, or log it, instead of a blank page.

Q2: I wrote the verb "POST", the path "/products/add", the header "Content-Type: application/json" and the body. The header "Content-Type: application/json" tells the server the body is JSON.

Q3:
$ curl -i https://dummyjson.com/products/195
HTTP/1.1 404 Not Found
The API gave me an id but did not save the product: it is a fake test API, it answers and then forgets.

Q4: The browser asks DNS for the IP address of the server. It opens a connection, and for https it also does the TLS handshake, then it sends the request: "GET /" with the headers. The server answers with the status code, the headers and the page. The browser reads the HTML, also asks for the CSS, images and JavaScript, then shows the page.