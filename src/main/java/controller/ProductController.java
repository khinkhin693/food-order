package controller;

import java.io.*;
import java.sql.SQLException;
import java.util.List;

import dao.CategoryDAO;
import dao.ProductDAO;
import dao.StockDAO;
import dao.LikedDAO;
import entity.Product;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/product")
@MultipartConfig(maxFileSize = 1024 * 1024 * 5)
public class ProductController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            ProductDAO productDAO = new ProductDAO();
            CategoryDAO categoryDAO = new CategoryDAO();
            StockDAO stockDao = new StockDAO();
            LikedDAO likedDAO = new LikedDAO();

            String action = req.getParameter("action");
            String categoryIdParam = req.getParameter("categoryId");

            Long selectedCategoryId = 0L; // default: All categories
            if (categoryIdParam != null && !categoryIdParam.isEmpty()) {
                try {
                    selectedCategoryId = Long.parseLong(categoryIdParam);
                } catch (NumberFormatException e) {
                    selectedCategoryId = 0L;
                }
            }

            // Categories dropdown
            req.setAttribute("categories", categoryDAO.getAllCategories());
            req.setAttribute("selectedCategoryId", selectedCategoryId);

            List<Product> products;

            if (action == null || action.equals("list")) {

                if (selectedCategoryId == 0) {
                    products = productDAO.getAllProducts();
                } else {
                    products = productDAO.getProductsByCategory(selectedCategoryId);
                }

                // Add stock qty & latest price
                for (Product p : products) {
                    p.setTotalQty(stockDao.getTotalRemainQty(p.getId()));
                    p.setPrice(stockDao.getLatestPrice(p.getId()));
                }

                // Add like status
                addLikeStatusToProducts(products, req, likedDAO);

                req.setAttribute("products", products);

            } else if ("edit".equals(action)) {

                Long id = Long.parseLong(req.getParameter("id"));
                Product product = productDAO.getProductById(id);

                // Like status for edit
                HttpSession session = req.getSession(false);
                if (session != null) {
                    Long userId = (Long) session.getAttribute("user_id");
                    if (userId != null) {
                        product.setLikedByUser(likedDAO.isLiked(product.getId(), userId));
                    }
                }

                req.setAttribute("product", product);

                products = productDAO.getAllProducts();
                for (Product p : products) {
                    p.setTotalQty(stockDao.getTotalRemainQty(p.getId()));
                    p.setPrice(stockDao.getLatestPrice(p.getId()));
                }

                addLikeStatusToProducts(products, req, likedDAO);
                req.setAttribute("products", products);

            } else if ("delete".equals(action)) {
                productDAO.deleteProduct(Long.parseLong(req.getParameter("id")));
                resp.sendRedirect("product?action=list");
                return;
            }

            req.getRequestDispatcher("/layouts/products.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // Helper method for adding like status
    private void addLikeStatusToProducts(List<Product> products, HttpServletRequest req, LikedDAO likedDAO) {
        HttpSession session = req.getSession(false);
        if (session != null) {
            Long userId = (Long) session.getAttribute("user_id");
            if (userId != null) {
                for (Product product : products) {
                    product.setLikedByUser(likedDAO.isLiked(product.getId(), userId));
                }
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            ProductDAO productDAO = new ProductDAO();

            String id = req.getParameter("id");
            String name = req.getParameter("name");
            String barcode = req.getParameter("barcode");
            String categoryIdStr = req.getParameter("category_id");
            Long categoryId = 0L;
            if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
                categoryId = Long.parseLong(categoryIdStr);
            }

            Part imagePart = req.getPart("image");
            byte[] imageBytes = null;
            if (imagePart != null && imagePart.getSize() > 0) {
                imageBytes = imagePart.getInputStream().readAllBytes();
            }

            Product p;
            if (id == null || id.isEmpty()) {
                // Add new product
                p = new Product(name, barcode, categoryId, imageBytes);
                productDAO.addProduct(p);
            } else {
                // Update existing product
                p = new Product(name, barcode, categoryId, imageBytes);
                p.setId(Long.parseLong(id));

                if (imageBytes == null) {
                    Product old = productDAO.getProductById(p.getId());
                    p.setImage(old.getImage());
                }

                productDAO.updateProduct(p);
            }

            resp.sendRedirect("product?action=list");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
