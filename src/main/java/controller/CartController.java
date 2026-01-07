package controller;

import java.io.IOException;
import java.sql.Date;

import dao.CartDAO;
import entity.Cart;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/cart")
public class CartController extends HttpServlet {

    private CartDAO cartDAO = new CartDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        System.out.println(">>> CartController doPost CALLED");

        if (session == null || session.getAttribute("user_id") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        Long userId = (Long) session.getAttribute("user_id");
        Long productId = Long.parseLong(req.getParameter("productId"));
        Double prices = Double.parseDouble(req.getParameter("prices"));
        int qty = Integer.parseInt(req.getParameter("qty"));

        Cart cart = new Cart(
                userId,
                productId,
                prices,
                qty,
                new Date(System.currentTimeMillis())
        );

        System.out.println("Inserting cart: userId=" + userId + ", productId=" + productId
                + ", price=" + prices + ", qty=" + qty);

        cartDAO.insert(cart);

        resp.getWriter().print("ADDED");
    }
}
