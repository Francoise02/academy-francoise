(function () {
    "use strict";

    function initHeroSliders() {
        document.querySelectorAll(".af-hero-swiper").forEach(function (el) {
            new Swiper(el, {
                loop: true,
                autoplay: {
                    delay: 5000,
                    disableOnInteraction: false
                },
                effect: "fade",
                fadeEffect: {
                    crossFade: true
                },
                speed: 800,
                pagination: {
                    el: el.querySelector(".swiper-pagination"),
                    clickable: true
                },
                navigation: {
                    nextEl: el.querySelector(".swiper-button-next"),
                    prevEl: el.querySelector(".swiper-button-prev")
                }
            });
        });
    }

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initHeroSliders);
    } else {
        initHeroSliders();
    }
})();
