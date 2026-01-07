package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.LikedDAO;
import dao.ProductDAO;
import entity.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/liked-history")
public class LikedHistoryController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            // Login မရှိရင် login page ကို redirect
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Long userId = (Long) session.getAttribute("user_id");

        try {
            LikedDAO likedDAO = new LikedDAO();
            ProductDAO productDAO = new ProductDAO();

            // User ရဲ့ liked product id list ကို ယူ
            List<Long> likedProductIds = likedDAO.getLikedProductIdsByUser(userId);

            // Product objects လည်းယူ
            List<Product> likedProducts = productDAO.getProductsByIds(likedProductIds);

            req.setAttribute("likedProducts", likedProducts);
            req.getRequestDispatcher("/layouts/Liked-history.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
