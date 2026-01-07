<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:import url="../layouts/headerlinks.jsp" />


<body>
   <nav class="navbar navbar-expand-lg bg-light sticky-top" 
    style="box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15);"> <!-- Navbar content -->
    <!----- sticy topဆို အပေါ်မှာဘဲရပ်နေမယ် ------->
    <div class="container"> <!----- containerတစ်ခုဖန်တီးမယ် ------->
    
        <!--===================== Main Logo ========================-->
		<a class="navbar-brand" href="index.jsp">
		    <img src="../icons/nomiApp.png" class="logo img-fluid" width="70px" height="70px" alt="">
		    <span style="color: #fa921e; margin-left:-15px;"><b>NOMI</b></span>
		</a>

        <!--============= Button collapse & navbar-toggler =========-->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <!--======================= nav-links ======================-->
        <div class="collapse navbar-collapse nav-item-hover" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"> <!----- icon link logo တစ်ခုဖန်တီးမယ် မူလ pageပြန်သွားမယ်။ ------->
                    <a href="index.jsp" class="nav-link smoothscroll" href="index.jsp#section_1">Home</a>
                </li>

<!-----                <li class="nav-item"> 
                    <a class="nav-link smoothscroll" href="index.jsp#section_2">Page</a>
                </li>

                <li class="nav-item"> 
                    <a class="nav-link smoothscroll" href="index.jsp#section_2">Service</a>
                </li>

                <li class="nav-item"> 
                    <a class="nav-link smoothscroll" href="index.jsp#section_2">Blog</a>
                </li>

                <li class="nav-item"> 
                    <a class="nav-link smoothscroll" href="index.jsp#section_4">
                        <img src="../icons/heart.png" class="logo img-fluid" width="20" height="20" alt="">
                    </a>
                </li>

                <li class="nav-item dropdown"> 
                    <a class="nav-link click-scroll dropdown-toggle" href="index.jsp#section_5" id="navbarLightDropdownMenuLink" role="button" data-bs-toggle="dropdown" aria-expanded="false">Language</a>
                    <ul class="dropdown-menu dropdown-menu-light" aria-labelledby="navbarLightDropdownMenuLink">
                        <li><a class="dropdown-item active" href="index.jsp">Myanmar</a></li>
                        <li><a class="dropdown-item" href="index.jsp">English</a></li>
                        <li><a class="dropdown-item" href="index.jsp">Japanese</a></li>
                    </ul>
                </li>
----->
                <li class="nav-item">
                    <a class="nav-link custom-border-btn btn me-2" href="createUser.jsp" class="nav-link" data-bs-toggle="modal1" data-bs-target="#mymodal1">Register</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link custom-border-btn btn" href="login.jsp" class="nav-link" data-bs-toggle="modal" data-bs-target="#mymodal">Login</a>
                </li>
            </ul>
        </div>
    </div>
</nav>
</body>