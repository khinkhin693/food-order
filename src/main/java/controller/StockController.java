package controller;

import java.io.*;
import java.sql.Date;
import java.util.List;
import dao.ProductDAO;
import dao.StockDAO;
import databasesetup.DBConnection;
import entity.Product;
import entity.Stock;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/stock")
@MultipartConfig
public class StockController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            StockDAO stockDAO = new StockDAO();
            ProductDAO productDAO = new ProductDAO();

            String action = req.getParameter("action");

            req.setAttribute("products", productDAO.getAllProducts());

            if(action == null || action.equals("list")) {
                req.setAttribute("stocks", stockDAO.getAllStocks());
            } else if("edit".equals(action)) {
                Long id = Long.parseLong(req.getParameter("id"));
                req.setAttribute("stock", stockDAO.getStockById(id));
                req.setAttribute("stocks", stockDAO.getAllStocks());
            } else if("delete".equals(action)) {
                stockDAO.deleteStock(Long.parseLong(req.getParameter("id")));
                resp.sendRedirect("stock?action=list");
                return;
            }

            req.getRequestDispatcher("/layouts/stock.jsp").forward(req, resp);

        } catch(Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            StockDAO stockDAO = new StockDAO();

            String id = req.getParameter("id");
            Long productId = Long.parseLong(req.getParameter("product_id"));
            Long insertQty = Long.parseLong(req.getParameter("insertQty"));
            Long remainQty = Long.parseLong(req.getParameter("remainQty"));
            double price = Double.parseDouble(req.getParameter("price"));
            double cost = Double.parseDouble(req.getParameter("cost"));
            Date insertDate = Date.valueOf(req.getParameter("insertDate"));
            Date expiryDate = Date.valueOf(req.getParameter("expiryDate"));

            Stock s = new Stock(productId, insertQty, remainQty, price, cost, insertDate, expiryDate);
            
            if(id == null || id.isEmpty()) {
                stockDAO.addStock(s);
            } else {
                s.setId(Long.parseLong(id));
                stockDAO.updateStock(s);
            }

            resp.sendRedirect("stock?action=list");

        } catch(Exception e) {
            throw new ServletException(e);
        }
    }
}
