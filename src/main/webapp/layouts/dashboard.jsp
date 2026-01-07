<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="../css/bootstrap.min.css">
    <link rel="stylesheet" href="../css/mandalay.css">
    <script src="https://kit.fontawesome.com/7ede276d3c.js" crossorigin="anonymous"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/animate.css/4.1.1/animate.min.css"/>
    
</head>
<c:import url="../layouts/mdy-menubar.jsp" />
<body class="bg-light">
<style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        
        .dashboard-container {
            padding: 20px;
        }
        
        .nomi-header {
            background-color: #4e73df;
            color: white;
            padding: 15px 20px;
            border-radius: 8px;
            margin-bottom: 20px;
        }
        
        .revenue-card {
            background-color: #1cc88a;
            color: white;
            display: flex;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            justify-content: space-between;
            padding:50px 50px;
        }
        .card-rev{
            text-align: center;
        }
        .table-title-ht {
            color: white;
            font-weight: 700;
        }
        .inventory-section {
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            box-shadow: 0 0.15rem 1.75rem 0 rgba(58, 59, 69, 0.15);
        }
        .action-buttons {
            display: flex;
            gap: 5px;
        }
        
        .btn-edit {
            background-color: #36b9cc;
            color: white;
            border: none;
            padding: 5px 10px;
            border-radius: 3px;
            font-size: 14px;
        }
        
        .btn-delete {
            background-color: #e74a3b;
            color: white;
            border: none;
            padding: 5px 10px;
            border-radius: 3px;
            font-size: 12px;
        }
        .category-item {
            display: inline-block;
            background-color: #f8f9fc;
            border: 1px solid #e3e6f0;
            border-radius: 5px;
            padding: 10px 15px;
            margin: 5px;
            font-weight: 600;
            color: #5a5c69;
        }
        .card-main{
            display: flex;
            gap: 50px;
        }
        .table-div {
            display: flex;
            justify-content: space-between;
            flex-wrap: wrap;
            gap: 20px;
        }
        .table-container {
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            width: calc(50% - 10px);
            margin-bottom: 20px;
            box-shadow: 0 0.15rem 1.75rem 0 rgba(58, 59, 69, 0.15);
        }
        
        .table-title {
            color: #5a5c69;
            font-weight: 700;
            margin-bottom: 15px;
            padding-bottom: 10px;
            border-bottom: 2px solid #e3e6f0;
        }
        
        .category-table {
            width: 100%;
            border-collapse: collapse;
        }
        
        .category-table th {
            background-color: #545454;
            color: white;
            padding: 12px 15px;
            text-align: left;
            font-weight: 600;
        }
        
        .category-table td {
            padding: 12px 15px;
            border-bottom: 1px solid #e3e6f0;
            color: #5a5c69;
        }
        
        .category-table tr:hover {
            background-color: #f8f9fc;
        }
        
        .action-buttons {
            display: flex;
            gap: 5px;
        }
        .no-column {
            width: 50px;
            
            text-align: center;
        }
        .action-width{
            min-width: 50px;
            max-width: 50px;
            width: 50px;
            
        }
        .name-column {
            width: 120px;
        }
        
        .action-column {
            width: 120px;
        }
        
        .revenue-value {
            font-size: 20px;
            font-weight: 700;
            margin-top: 5px;
        }
        
        @media (max-width: 768px) {
            .dashboard-container {
                padding: 10px;
            }
            
            .category-table {
                font-size: 14px;
            }
            
            .category-table td,
            .category-table th {
                padding: 8px 10px;
            }
            
            .table-container {
                width: 100%;
            }
            
            .table-div {
                flex-direction: column;
            }
            
            .revenue-card {
                flex-direction: column;
                padding: 10px 20px;
                gap: 20px;
            }
            
            .card-main {
                flex-wrap: wrap;
                gap: 20px;
                justify-content: center;
            }
        }
    </style>
</head>
<body>
    <div class="container dashboard-container">
        <div class="row">
            <div class="col-md-12">
                <!-- Daily Revenue -->
                <div class="revenue-card">
           <div class="card-rev">
                <h4 class="table-title-ht">Daily Revenue</h4>
                <div class="revenue-value">${dailyRevenue} Ks</div>
           </div>
           <div class="card-rev">
                <h4 class="table-title-ht">Weekly Revenue</h4>
                <div class="revenue-value">${weeklyRevenue} Ks</div>
           </div>
           <div class="card-rev">
                <h4 class="table-title-ht">Monthly Revenue</h4>
                <div class="revenue-value">${monthlyRevenue} Ks</div>
           </div>
        </div>

                
                <!-- Inventory Status -->
                <div class="inventory-section">
          <h4 class="table-title">Inventory Status</h4>
          <div class="card-main">
      
              <div class="card1">
                  <h5>Categories</h5>
                  <div class="category-item">${categoryCount}</div>
              </div>
      
              <div class="card1">
                  <h5>Products</h5>
                  <div class="category-item">${productCount}</div>
              </div>
      
              <div class="card1">
                  <h5>Payments</h5>
                  <div class="category-item">${paymentCount}</div>
              </div>
      
              <div class="card1">
                  <h5>Users</h5>
                  <div class="category-item">${userCount}</div>
              </div>
      
              <div class="card1">
                  <h5>Orders</h5>
                  <div class="category-item">${orders.size()}</div> <!-- OrderDAO မထည့်သေး -->
              </div>
      
          </div>
      </div>             
                <!-- Two Tables Side by Side -->
                <div class="table-div">
                    <!-- First Table -->
                    <div class="table-container animate__animated animate__fadeInUp">
                        <h4 class="table-title">Top Selling Food</h4>
                        <table class="category-table">
                <thead>
                    <tr>
                        <th>No</th>
                        <th>Name</th>
                        <th style="min-width:180px; max-width:180px; width:180px;">Quantity Sold</th>
                    </tr>
                </thead>
                <tbody>
            
                <c:if test="${empty topProducts}">
                    <tr>
                        <td colspan="3" style="text-align:center;">No data</td>
                    </tr>
                </c:if>
            
                <c:forEach var="p" items="${topProducts}" varStatus="loop">
                <tr>
                        <td>${loop.index + 1}</td>
                        <td>${p.name}</td>
                        <td>${p.soldQty}</td>
                    </tr>
                </c:forEach>
            
                </tbody>
            </table>

                    </div>

                    <!-- Second Table -->
                    <div class="table-container animate__animated animate__fadeInUp">
              <h4 class="table-title">User Order Status</h4>
              <table class="category-table">
                  <thead>
                      <tr>
                          <th class="no-column">No</th>
                          <th class="name-column">Name</th>
                          <th class="action-width">Action</th>
                      </tr>
                  </thead>
                  <tbody>
                  
             <c:forEach var="o" items="${orders}" varStatus="status">
                <tr>
                    <td>${status.index + 1}</td>
                    <td>${o.user_name}</td>
                    <td>
                        <!-- Button triggers modal -->
                        <button class="btn-edit" data-bs-toggle="modal" data-bs-target="#orderModal${status.index}">
                            <i class="fas fa-eye"></i> See Detail
                        </button>
            
                       <!-- Modal တစ်ခုစီအတွက် မှန်ကန်တဲ့ structure -->
                  <div class="modal fade" id="orderModal${status.index}" tabindex="-1" aria-labelledby="orderModalLabel${status.index}" aria-hidden="true">
                      <div class="modal-dialog">
                          <div class="modal-content">
                              <div class="modal-header">
                                  <h5 class="modal-title" id="orderModalLabel${status.index}">Order Details - ${o.order_no}</h5>
                                  <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                              </div>
                              <div class="modal-body">
                                  <ul>
                                      <c:forEach var="d" items="${o.orderDetails}">
                                          <li>${d.productName} - Qty: ${d.qty}</li>
                                      </c:forEach>
                                  </ul>
                              </div>
                              <div class="modal-footer">
                                  <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                              </div>
                          </div>
                      </div>
                  </div>
            
                    </td>
                </tr>
            </c:forEach>
                  </tbody>
              </table>
          </div>
          </div>
                <!-- Two More Tables Side by Side -->
                <div class="table-div">
                    <!-- Third Table -->
          <div class="table-container animate__animated animate__fadeInUp">
              <h4 class="table-title">Low Quantity Food</h4>
          
              <table class="category-table">
                  <thead>
                      <tr>
                          <th class="no-column">No</th>
                          <th class="name-column">Product name</th>
                          <th style="min-width:80px; max-width:80px; width:80px;"> Quantity </th>
                          </tr>
                  </thead>
                  <tbody>
          
                  <c:if test="${empty lowStocks}">
                      <tr>
                          <td colspan="3" style="text-align:center;">No low stock items</td>
                      </tr>
                  </c:if>
          
                  <c:forEach var="s" items="${lowStocks}" varStatus="i">
                      <tr>
                          <td>${i.index + 1}</td>
                          <td>${s.productName}</td>
                          <td class="text-danger fw-bold">${s.remainQty}</td>
                      </tr>
                  </c:forEach>
          
                  </tbody>
              </table>
          </div>


                    <!-- Fourth Table -->
                    <div class="table-container animate__animated animate__fadeInUp">
                        <h4 class="table-title">Nearly Expiry Food</h4>
                        <table class="category-table">
                            <thead>
                                <tr>
                                    <th class="no-column">No</th>
                                    <th class="name-column">Product name</th>
                                    <th>Expiry date</th>
                                </tr>
                            </thead>
                            <tbody>
                               <c:forEach var="s" items="${nearlyExpiryStocks}" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${s.productName}</td>
                    <td class="text-danger" style="min-width:80px; max-width:80px; width:80px;">${s.expiryDate}</td>
                </tr>
                </c:forEach>

                            </tbody>
                        </table>
                    </div>
                </div>
                
            
        </div>
    </div>

<script src="../js/jquery-3.7.1.min.js"></script>
<script src="../js/bootstrap.bundle.min.js"></script>
<script src="../js/index.js"></script>
    
    <script>
        // Add some interactivity to the buttons
        $(document).ready(function() {
            // Table row hover effect
            $('.category-table tbody tr').hover(
                function() {
                    $(this).css('background-color', '#f0f8ff');
                },
                function() {
                    $(this).css('background-color', '');
                }
            );
            
            // Add click effect to category items
            $('.category-item').click(function() {
                $(this).css({
                    'background-color': '#4e73df',
                    'color': 'white'
                });
                
                setTimeout(() => {
                    $(this).css({
                        'background-color': '#f8f9fc',
                        'color': '#5a5c69'
                    });
                }, 500);
            });
        });
    </script>