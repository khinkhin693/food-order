package controller;

import java.io.IOException;

import dao.ProductDAO;
import databasesetup.DBConnection;
import entity.Product;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product-image")
public class ProductImageServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try {
            Long id = Long.parseLong(req.getParameter("id"));
            ProductDAO dao = new ProductDAO();
            Product p = dao.getProductById(id);

            if (p != null && p.getImage() != null) {
                resp.setContentType("image/jpg");
                resp.getOutputStream().write(p.getImage());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
