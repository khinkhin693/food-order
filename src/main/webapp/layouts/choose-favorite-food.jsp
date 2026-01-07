<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
	<!--================= css and bootstrap ================== -->
	<c:import url="../layouts/headerlinks.jsp" />
	
</head>
<body>
<!--===================== Choose Your Favourite Food ==================-->
<div class="container middle">
    <h4 style="color: green; font-style: italic; padding-bottom:20px">Popular menu</h4>
    <h1 style=" padding-bottom: 20px">Choose Your Favorite Food</h1>

    <div class="d-flex flex-wrap justify-content-center gap-3 mt-3 w-80">
        <button class="btn btn-danger btn-lg flex-fill px-4 py-2 btn-all" style="font-size:16px;">All</button>
        <button class="btn btn-outline-dark btn-lg flex-fill px-4 py-2 btn-beverage" style="font-size:16px;">Beverage</button>
        <button class="btn btn-outline-dark btn-lg flex-fill px-4 py-2 btn-dessert" style="font-size:16px;">Desserts</button>
        <button class="btn btn-outline-dark btn-lg flex-fill px-4 py-2 btn-dishes" style="font-size:16px;">Main Dishes</button>
        <button class="btn btn-outline-dark btn-lg flex-fill px-4 py-2 btn-seafood" style="font-size:16px;">Sea Food</button>
        <button class="btn btn-outline-dark btn-lg flex-fill px-4 py-2 btn-juice" style="font-size:16px;">Juice</button>
    </div>

    <!-----------All------------>
    <div class="row g-3 mt-4 All "> <!-- g-1 = 0.25rem gap ≈ 4px -->
        <div class="col-md-3"> <!-- column size ကို လိုအပ်သလို ပြင်နိုင် -->
            <div class="card">
                <img src="../images/ultra.png " class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/grape.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/tomatojam.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/nabati.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>
    </div>

    <!-----------Beverage------------>
    <div class="row g-3 mt-5 Beverage d-none"> <!-- g-1 = 0.25rem gap ≈ 4px -->
        <div class="col-md-3"> <!-- column size ကို လိုအပ်သလို ပြင်နိုင် -->
            <div class="card">
                <img src="../images/ultra.png " class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/grape.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/tomatojam.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/nabati.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>
    </div>

    <!-----------Desserts------------>
    <div class="row g-3 mt-5 Desserts d-none"> <!-- g-1 = 0.25rem gap ≈ 4px -->
        <div class="col-md-3"> <!-- column size ကို လိုအပ်သလို ပြင်နိုင် -->
            <div class="card">
                <img src="../images/ultra.png " class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/grape.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/tomatojam.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/nabati.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>
    </div>

    <!-----------Dishes------------>
    <div class="row g-3 mt-5 Dishes d-none"> <!-- g-1 = 0.25rem gap ≈ 4px -->
        <div class="col-md-3"> <!-- column size ကို လိုအပ်သလို ပြင်နိုင် -->
            <div class="card">
                <img src="../images/ultra.png " class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/grape.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/tomatojam.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/nabati.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>
    </div>

    <!-----------Sea food------------>
    <div class="row g-3 mt-5 SeaFood d-none"> <!-- g-1 = 0.25rem gap ≈ 4px -->
        <div class="col-md-3"> <!-- column size ကို လိုအပ်သလို ပြင်နိုင် -->
            <div class="card">
                <img src="../images/ultra.png " class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/grape.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/tomatojam.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/nabati.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>
    </div>

    <!-----------Juice------------>
    <div class="row g-3 mt-5 Juice d-none"> <!-- g-1 = 0.25rem gap ≈ 4px -->
        <div class="col-md-3"> <!-- column size ကို လိုအပ်သလို ပြင်နိုင် -->
            <div class="card">
                <img src="../images/ultra.png " class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/grape.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/tomatojam.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card">
                <img src="../images/nabati.jpg" class="card-img-top short-img" alt="...">
                <div class="card-body">
                    <h5 class="card-title">Card title</h5>
                    <p class="card-text">Some quick example text to build on the card title and make</p>
                    <a href="#" class="btn btn-primary bestsellingbtn">View</a>
                </div>
            </div>
        </div>
    </div>
</div>
</body>