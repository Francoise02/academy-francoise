(function ($) {
    "use strict";

    $(document).ready(function () {
        $(".af-card").each(function (index) {
            $(this).css("animation-delay", (index * 0.1) + "s");
            $(this).addClass("af-card-animated");
        });

        $("[data-toggle-details]").on("click", function () {
            var target = $(this).data("toggle-details");
            $("#" + target).slideToggle(300);
            $(this).toggleClass("active");
        });

        $(".af-nav-toggle").on("click", function () {
            $(".af-nav").toggleClass("af-nav-open");
        });
    });

})(jQuery);
