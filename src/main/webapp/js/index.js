$(document).ready(function() {
    $(".btn-toggle").click(function(e){
        e.preventDefault();  // <a> element သုံးထားရင် default behavior ပိတ်ရန်
        $(".food").fadeToggle("slow"); // ဖျောက်/ပြန်ဖော် animation
    });
});

$(document).ready(function(){
    $(window).on("scroll", function(){
        let elementTop = $(".cover2page").offset().top;
        let elementBottom = elementTop + $(".cover2page").outerHeight();
        let windowTop = $(window).scrollTop();
        let windowBottom = windowTop + $(window).height();

        // element က viewport ထဲဝင်နေသလား စစ်ခြင်း
        if (windowBottom > elementTop && windowTop < elementBottom) {
            // စာ animation
            $(".cover2pageHP")
                .addClass("animate__animated animate__fadeInLeft")
                .css("opacity", "1");

            // ပုံ animation
            $(".coverFood img")
                .addClass("animate__animated animate__rotateIn animate__slow")
                .css("opacity", "1");
        } else {
            $(".cover2pageHP")
                .removeClass("animate__fadeInLeft")
                .css("opacity", "0");

            $(".coverFood img")
                .removeClass("animate__rotateIn animate__slow")
                .css("opacity", "0");
        }
    });
});

/*--===================== Location ==================-*/
$(document).ready(function(){
    $(window).on("scroll", function(){
        let elementTop = $(".distnationIcon").offset().top;
        let windowBottom = $(window).scrollTop() + $(window).height();

        if (windowBottom > elementTop + 100) {
            $(".distnationIcon")
                .addClass("animate__animated animate__zoomIn")  // zoom effect
                .css("opacity", "1");
        } else {
            $(".distnationIcon")
                .removeClass("animate__zoomIn")
                .css("opacity", "0");
        }
    });
});

/*-----------------Choose Your fovourite food----------*/
$(document).ready(function(){
    function animateCards() {
        let windowBottom = $(window).scrollTop() + $(window).height();

        $(".All .col-md-3").each(function(index){
            let cardTop = $(this).offset().top;

            if(windowBottom > cardTop + 50){
                // Stagger effect: card တစ်ခုချင်းစီ 150ms ကြာပြီး show
                setTimeout(() => {
                    $(this).css({
                        "opacity": "1",
                        "transform": "translateY(0)"
                    }).addClass("animate__animated animate__fadeInUp");
                }, index * 150);
            } else {
                $(this).css({
                    "opacity": "0",
                    "transform": "translateY(30px)"
                }).removeClass("animate__fadeInUp");
            }
        });
    }

    // Scroll event
    $(window).on("scroll", animateCards);

    // Page load မှာလည်း check
    animateCards();
});


/*------------------ Popular shope--------------------- */
$(document).ready(function(){
    $(window).on("scroll", function(){
        let mapTop = $("#mapCol").offset().top;
        let windowBottom = $(window).scrollTop() + $(window).height();

        if(windowBottom > mapTop + 100){
            if(!$("#mapCol").hasClass("animate__fadeInLeft")){
                $("#mapCol").addClass("animate__animated animate__fadeInLeft").css("opacity", "1");
            }
        } else {
            if($("#mapCol").hasClass("animate__fadeInLeft")){
                $("#mapCol").removeClass("animate__fadeInLeft").css("opacity", "0");
            }
        }
    });
});


/*------------------Popular menu------------------ */
$(document).ready(function() {

    $(".btn-all").click(function(){
        /*-----All show------ */
        $(".All").show("slow")
        /*----others hide---- */
        $(".Beverage,.Desserts,.Dishes,.SeaFood,.Juice ").hide("slow")
         // ----Button color change----
        $(".btn-beverage,.btn-dessert,.btn-dishes,.btn-seafood,.btn-juice").removeClass("btn-dark").addClass("btn-outline-dark")
        $(this).removeClass("btn-outline-dark").addClass("btn-danger"); // click လုပ်တဲ့ button
    })

    $(".btn-beverage").click(function() {
        /*----others hide---- */
        $(".All,.Desserts,.Dishes,.SeaFood,.Juice").hide("slow")
        /*-----All show------ */
        $(".Beverage").removeClass("d-none")
        $(".Beverage").show("slow")
        // ----Button color change----
        $(".btn-dessert,.btn-dishes,.btn-seafood,.btn-juice").removeClass("btn-dark").addClass("btn-outline-dark")
        $(this).removeClass("btn-outline-dark").addClass("btn-dark"); // click လုပ်တဲ့ button
    })

    $(".btn-dessert").click(function() {
        /*----others hide---- */
        $(".All,.Beverage,.Dishes,.SeaFood,.Juice ").hide("slow")
        /*-----All show------ */
        $(".Desserts").removeClass("d-none")
        $(".Desserts").show("slow")
        // ----Button color change----
        $(".btn-beverage,.btn-dishes,.btn-seafood,.btn-juice").removeClass("btn-dark").addClass("btn-outline-dark")
        $(this).removeClass("btn-outline-dark").addClass("btn-dark"); // click လုပ်တဲ့ button
    })

        $(".btn-dishes").click(function() {
        /*----others hide---- */
        $(".All,.Desserts,.Beverage,.SeaFood,.Juice").hide("slow")
        /*-----All show------ */
        $(".Dishes").removeClass("d-none")
        $(".Dishes").show("slow")
        // ----Button color change----
        $(".btn-beverage,.btn-dessert,.btn-seafood,.btn-juice").removeClass("btn-dark").addClass("btn-outline-dark")
        $(this).removeClass("btn-outline-dark").addClass("btn-dark"); // click လုပ်တဲ့ button
    })

        $(".btn-seafood").click(function() {
        /*----others hide---- */
        $(".All,.Desserts,.Beverage,.Dishes,.Juice").hide("slow")
        /*-----All show------ */
        $(".SeaFood").removeClass("d-none")
        $(".SeaFood").show("slow")
        // ----Button color change----
        $(".btn-beverage,.btn-dessert,.btn-dishes,.btn-dishes,.btn-juice").removeClass("btn-dark").addClass("btn-outline-dark")
        $(this).removeClass("btn-outline-dark").addClass("btn-dark"); // click လုပ်တဲ့ button
    })

        $(".btn-juice").click(function() {
        /*----others hide---- */
        $(".All,.Desserts,.Beverage,.Dishes,.SeaFood").hide("slow")
        /*-----All show------ */
        $(".Juice").removeClass("d-none")
        $(".Juice").show("slow")
        // ----Button color change----
       $(".btn-beverage,.btn-dessert,.btn-dishes,.btn-dishes,.btn-seafood").removeClass("btn-dark").addClass("btn-outline-dark")
        $(this).removeClass("btn-outline-dark").addClass("btn-dark"); // click လုပ်တဲ့ button
    })
})


/*------------------Healthy----------------- */
$(document).ready(function(){
    $(window).on("scroll", function(){
        let leftTop = $("#leftColText").offset().top;
        let windowBottom = $(window).scrollTop() + $(window).height();

        if(windowBottom > leftTop + 100){
            $("#leftColText").css({
                "opacity": "1",
                "transform": "scale(1)"
            });
        } else {
            $("#leftColText").css({
                "opacity": "0",
                "transform": "scale(0.8)"
            });
        }
    });
});


/*------------------Deliver----------------- */
$(document).ready(function(){
    $(window).on("scroll", function(){
        // Left Column animation
        let leftTop = $("#leftCol").offset().top;
        let windowBottom = $(window).scrollTop() + $(window).height();
        if(windowBottom > leftTop + 100){
            if(!$("#leftCol").hasClass("animate__fadeInLeft")){
                $("#leftCol").addClass("animate__animated animate__fadeInLeft").css("opacity", "1");
            }
        } else {
            if($("#leftCol").hasClass("animate__fadeInLeft")){
                $("#leftCol").removeClass("animate__fadeInLeft").css("opacity", "0");
            }
        }

        // Right Column animation
        let rightTop = $("#rightCol").offset().top;
        if(windowBottom > rightTop + 100){
            if(!$("#rightCol").hasClass("animate__fadeInRight")){
                $("#rightCol").addClass("animate__animated animate__fadeInRight").css("opacity", "1");
            }
        } else {
            if($("#rightCol").hasClass("animate__fadeInRight")){
                $("#rightCol").removeClass("animate__fadeInRight").css("opacity", "0");
            }
        }
    });
});



/*=============================Call Mandalay============================ */
//document.getElementById("Call-Mandalay").addEventListener("click", function(){
  //  window.location.href = "Mandalay-group.jsp";
//});


// const courseRow = document.getElementById("courserow");

//     function autoScroll() {
//         courseRow.scrollBy({
//             left: 1, // scroll by 1 pixel
//             behavior: 'smooth'
//         });

//         // If reached end, go back to start
//         if (courseRow.scrollLeft + courseRow.clientWidth >= courseRow.scrollWidth) {
//             courseRow.scrollTo({ left: 0, behavior: 'smooth' });
//         }
//     }

//     // scroll every 50ms (you can adjust to make it slower or faster)
//     setInterval(autoScroll, 2000);
