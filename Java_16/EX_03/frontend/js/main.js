import { computed, createApp } from "vue";
import { route, linkTo } from "./router.js";
import SiteHeader from "./components/SiteHeader.js";
import HomePage from "./pages/HomePage.js";
import MenuPage from "./pages/MenuPage.js";
import CounterPage from "./pages/CounterPage.js";
import OrdersPage from "./pages/OrdersPage.js";
import CustomersPage from "./pages/CustomersPage.js";
import ReportPage from "./pages/ReportPage.js";
import StatusPage from "./pages/StatusPage.js";

const PAGES = {
  "/": HomePage,
  "/menu": MenuPage,
  "/counter": CounterPage,
  "/orders": OrdersPage,
  "/customers": CustomersPage,
  "/report": ReportPage,
  "/status": StatusPage,
};

const NotFoundPage = {
  setup: () => ({ linkTo }),
  template: `<section class="page"><div class="empty-state"><strong>This page does not exist.</strong>
    <p><a :href="linkTo('/')">Back to the home page</a></p></div></section>`,
};

createApp({
  components: { SiteHeader },
  setup() {
    const page = computed(() => PAGES[route.path] ?? NotFoundPage);
    const isHome = computed(() => route.path === "/");
    return { page, route, isHome };
  },
  template: `
    <div class="site-frame" :class="{ 'site-frame-home': isHome }">
      <SiteHeader />
      <main class="main-content">
        <component :is="page" :key="route.path" />
      </main>
      <footer class="page-footer">Bubble &amp; Co · a frontend for your Spring Boot API</footer>
    </div>
  `,
}).mount("#app");
