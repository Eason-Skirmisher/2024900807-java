import { computed, onMounted } from "vue";
import { api } from "../api.js";
import { CREDITS, FEATURED_DRINK_ID } from "../config.js";
import { formatFen, kindLabel } from "../format.js";
import { linkTo } from "../router.js";
import { useRequest } from "../use-request.js";
import DrinkImage from "../components/DrinkImage.js";
import ErrorBanner from "../components/ErrorBanner.js";

const SHOWCASE_TONES = ["berry", "plum", "leaf"];

export default {
  name: "HomePage",
  components: { DrinkImage, ErrorBanner },
  setup() {
    const drinks = useRequest(api.drinks, []);
    onMounted(drinks.load);

    const featured = computed(() =>
      drinks.data.value.find((drink) => drink.id === FEATURED_DRINK_ID) ?? drinks.data.value[0]);
    const showcase = computed(() =>
      drinks.data.value.filter((drink) => drink !== featured.value).slice(0, SHOWCASE_TONES.length));

    return { drinks, featured, showcase, SHOWCASE_TONES, CREDITS, formatFen, kindLabel, linkTo };
  },
  template: `
    <div class="home-page">
      <section class="cafe-hero" aria-labelledby="home-title">
        <div class="cafe-hero-copy">
          <h1 id="home-title">{{ featured ? featured.name : "Bubble & Co" }}</h1>
          <p class="hero-description">
            {{ featured ? kindLabel(featured.kind) + ", made your way. Size M or L, with the toppings you love." : "Milk tea, fruit tea and smoothies, one cup at a time." }}
          </p>
          <a class="hero-button" :href="linkTo('/menu')">Explore menu <span aria-hidden="true">↗</span></a>
        </div>

        <div class="featured-visual">
          <div class="featured-orbit" aria-hidden="true"></div>
          <img class="featured-photo" src="images/hero.png" alt="" width="900" height="1599" fetchpriority="high">
          <span v-if="featured" class="featured-price">{{ formatFen(featured.priceMFen) }}</span>
        </div>

        <aside class="hero-notes" aria-label="About our drinks">
          <div class="hero-note">
            <span class="note-medallion" aria-hidden="true">
              <svg viewBox="0 0 48 48"><circle cx="24" cy="24" r="16"/><circle cx="24" cy="24" r="3"/><path d="M24 8v13m0 6v13M8 24h13m6 0h13M13 13l9 9m4 4 9 9M35 13l-9 9m-4 4-9 9"/></svg>
            </span>
            <span><strong>Real fruit</strong><small>Fresh, bright and refreshing</small></span>
          </div>
          <div class="hero-note">
            <span class="note-medallion" aria-hidden="true">
              <svg viewBox="0 0 48 48"><path d="M17 12h14l-2 26H19z"/><path d="M15 12h18M26 12l3-6"/></svg>
            </span>
            <span><strong>Size M or L</strong><small>A bigger cup when you need it</small></span>
          </div>
          <a class="hero-note hero-note-link" :href="linkTo('/counter', featured ? { drink: featured.id } : {})">
            <span class="note-medallion" aria-hidden="true">
              <svg viewBox="0 0 48 48"><path d="M24 10v28M10 24h28"/><circle cx="24" cy="24" r="17"/></svg>
            </span>
            <span><strong>Make it yours</strong><small>Ice and toppings, your way</small></span>
          </a>
        </aside>
      </section>

      <div v-if="drinks.error.value" class="home-error">
        <ErrorBanner :error="drinks.error.value" retry @retry="drinks.load" />
      </div>

      <section class="home-showcase" aria-label="More drinks from the menu">
        <div class="showcase-grid">
          <article v-for="(drink, index) in showcase" :key="drink.id" class="showcase-item">
            <a class="showcase-link" :href="linkTo('/counter', { drink: drink.id })" :aria-label="'Order ' + drink.name">
              <span class="showcase-image-wrap" :class="'showcase-' + SHOWCASE_TONES[index]">
                <DrinkImage :drink-id="drink.id" :name="drink.name" />
              </span>
              <h2>{{ drink.name }}</h2>
              <p>{{ formatFen(drink.priceMFen) }}</p>
              <span class="showcase-action">Customize <span aria-hidden="true">↗</span></span>
            </a>
          </article>
        </div>

        <figure class="credits">
          <p class="credits-names">
            <span lang="en">{{ CREDITS.nameEnglish }}</span>
            <span class="credits-separator" aria-hidden="true">·</span>
            <span lang="zh-CN">{{ CREDITS.nameChinese }}</span>
          </p>
          <p class="credits-message" lang="en">{{ CREDITS.about }}</p>
        </figure>
      </section>
    </div>
  `,
};
