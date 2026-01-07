<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<div> <c:import url="../layouts/user-menubar.jsp" /></div> 
    <title>Payment Successful</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f5f6fa;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .success-card {
            background: #fff;
            padding: 40px;
            border-radius: 15px;
            text-align: center;
            box-shadow: 0 10px 25px rgba(0,0,0,0.1);
            max-width: 400px;
            width: 100%;
        }
        .success-card h1 {
            color: #28a745;
            font-size: 60px;
            margin-bottom: 20px;
        }
        .success-card p {
            font-size: 18px;
            color: #333;
            margin-bottom: 30px;
        }
        .success-card .btn {
            background-color: #28a745;
            color: #fff;
            padding: 10px 25px;
            border-radius: 8px;
            transition: 0.3s;
        }
        .success-card .btn:hover {
            background-color: #218838;
            color: #fff;
        }
    </style>
</head>
<body>

    <div class="success-card">
        <h1>✅</h1>
        <h2>Payment Successful!</h2>
        <p>Thank you for your payment. Your transaction has been completed successfully.</p>
        <form action="<c:url value='/layouts/User-group.jsp' />" method="get">
            <button type="submit" class="btn">OK</button>
        </form>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
