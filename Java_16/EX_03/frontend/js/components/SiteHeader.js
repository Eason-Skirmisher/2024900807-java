import { ref, watch } from "vue";
import { route, linkTo } from "../router.js";

const LINKS = [
  { path: "/", label: "Home" },
  { path: "/menu", label: "Menu" },
  { path: "/counter", label: "Counter" },
  { path: "/orders", label: "Orders" },
  { path: "/customers", label: "Customers" },
  { path: "/report", label: "Report" },
  { path: "/status", label: "API check" },
];

export default {
  name: "SiteHeader",
  setup() {
    const menuOpen = ref(false);
    watch(() => route.path, () => { menuOpen.value = false; });
    const isActive = (path) => route.path === path;
    return { LINKS, menuOpen, isActive, linkTo };
  },
  template: `
    <header class="site-header">
      <a class="site-brand" :href="linkTo('/')" aria-label="Bubble & Co home">
        <span class="site-brand-mark" aria-hidden="true"><span class="brand-straw"></span><span class="brand-cup"></span></span>
        <span>Bubble <em>&amp;</em> Co</span>
      </a>
      <button class="site-menu-toggle" type="button" aria-controls="site-navigation"
              :aria-expanded="menuOpen" aria-label="Open navigation" @click="menuOpen = !menuOpen">
        <span></span><span></span><span></span>
      </button>
      <nav id="site-navigation" class="site-navigation" :class="{ open: menuOpen }" aria-label="Main navigation">
        <a v-for="link in LINKS" :key="link.path" :href="linkTo(link.path)"
           :class="{ active: isActive(link.path) }" :aria-current="isActive(link.path) ? 'page' : null">{{ link.label }}</a>
      </nav>
      <a class="header-action" :href="linkTo('/counter')">New order <span aria-hidden="true">↗</span></a>
    </header>
  `,
};
