# Bubble & Co — the frontend of the Bubble Tea Shop

The screen of the shop. It calls **your** Spring Boot API on `http://localhost:8080/api`.
You write the API. Do not change this frontend: the only file you may edit is `js/config.js`.

Designed by a student of the database course, rewritten in Vue 3 for this exercise.

## Start it

1. Start the database (`docker compose up -d`) and your API (`mvn spring-boot:run`).
2. In this folder, serve the page with `jwebserver`, the small web server of the JDK 21:

   ```bash
   jwebserver -p 5500
   ```

   Keep this terminal open while you use the page. Stop it with Ctrl+C.
   A double-click on `index.html` does not work: the browser needs a server.
3. Open **http://localhost:5500**. `jwebserver` prints `http://127.0.0.1:5500/`: it works too
   if your `CorsConfig` allows the two origins, `http://localhost:5500` and `http://127.0.0.1:5500`.
4. Open the page **API check**: it sends the GET requests of the contract and shows what your API answers.
   A red line says what is wrong, like `200, but the drinks are not sorted: cheapest first`.
   At the top, `Level 1: 6 / 6` counts the green lines of each level.

No `npm install`, no internet: Vue is in `lib/`.

## The pages and the URLs they call

| Page | What it does | URLs | Level |
|---|---|---|---|
| Home, Menu | Shows the drinks, size M and L | `GET /api/drinks` | 1 |
| Customers | Lists, adds, edits, deletes customers | `GET`, `POST /api/customers` · `PUT`, `DELETE /api/customers/{id}` | 1 |
| Counter | Chooses a customer, adds cups, pays or cancels | `GET /api/toppings` · `POST /api/orders` · `POST /api/orders/{id}/cups` · `GET /api/orders/{id}` · `POST /api/orders/{id}/pay` · `POST /api/orders/{id}/cancel` | 2 |
| Orders | Finds an order, lists the orders by status | `GET /api/orders/{id}` · `GET /api/orders?status=PAID` | 2 |
| Report | Revenue and best sellers | `GET /api/report` · `GET /api/orders?status=PAID` | 3 |
| API check | Checks the GET requests of the contract | all the GET requests | 1–3 |

The JSON is the one of the contract in the subject of the final project. One more, not shown in the subject:

```json
GET /api/toppings · 200
[{"code":"PEARL","priceFen":200},{"code":"COCONUT","priceFen":200},{"code":"PUDDING","priceFen":300},{"code":"REDBEAN","priceFen":200}]
```

## The page checks nothing

The page sends what you choose, even a hot smoothie or an empty name. **Your API** decides: it computes the prices and applies the rules of the shop. When it refuses, the page shows the request, the code and your JSON error:

```
POST /api/orders/1/cups → 400 ICE_NOT_ALLOWED
HOT is not allowed for a SMOOTHIE
```

- `NO_ANSWER`: your API is stopped, or CORS blocks the page. Run `curl localhost:8080/api/drinks`, then press F12, tab Console.
- `HTTP_404`: Spring did not find the URL. It is not in your API yet, or the verb or the path is wrong.
- `HTTP_500`: a bug in your code. The real message is in the terminal of your API.
- Any other `HTTP_…`: your error does not follow the contract `{"status", "error", "message"}`.

## The files

```
index.html            the page: loads Vue and js/main.js
css/cafe.css          all the styles
js/config.js          the URL of your API, the credits of the home page
js/api.js             every call to the API, in one place
js/router.js          the page is in the URL: #/menu, #/orders?id=3
js/use-request.js     one API call: its data, its error, loading
js/format.js          money in fen → ¥14.00, the labels
js/components/        the header, the error banner, a drink photo, a receipt
js/pages/             one file per page
images/drinks/D01.png the photo of each drink, by its id
images/toppings/      the photo of each topping, by its code
lib/                  Vue 3.5.13, the version for the browser
```
