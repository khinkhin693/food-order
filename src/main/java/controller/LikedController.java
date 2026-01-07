//package controller;
//
//import java.io.IOException;
//import dao.LikedDAO;
//import entity.Liked;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//@WebServlet("/liked")
//public class LikedController extends HttpServlet {
//    
//    private LikedDAO likedDAO = new LikedDAO();
//    
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
//            throws IOException {
//        
//        System.out.println("\n========== LIKED CONTROLLER HIT ==========");
//        
//        HttpSession session = req.getSession();
//        Long userId = (Long) session.getAttribute("user_id");
//        
//        System.out.println("1. Session ID: " + session.getId());
//        System.out.println("2. User ID from session: " + userId);
//        
//        // Login check
//        if (userId == null) {
//            System.out.println("❌ ERROR: User not logged in (user_id is null)");
//            resp.setStatus(401); // UNAUTHORIZED
//            resp.getWriter().print("LOGIN_REQUIRED");
//            return;
//        }
//        
//        String productIdStr = req.getParameter("productId");
//        System.out.println("3. Product ID from request parameter: " + productIdStr);
//        
//        if (productIdStr == null || productIdStr.trim().isEmpty()) {
//            System.out.println("❌ ERROR: productId parameter is missing");
//            resp.setStatus(400); // BAD_REQUEST
//            resp.getWriter().print("NO_PRODUCT_ID");
//            return;
//        }
//        
//        try {
//            Long productId = Long.parseLong(productIdStr);
//            System.out.println("4. Parsed Product ID: " + productId);
//            
//            boolean isAlreadyLiked = likedDAO.isLiked(productId, userId);
//            System.out.println("5. Is already liked? " + isAlreadyLiked);
//            
//            if (isAlreadyLiked) {
//                // Already liked - unlike it
//                likedDAO.delete(productId, userId);
//                System.out.println("✅ ACTION: Deleted like (unliked)");
//                resp.getWriter().print("UNLIKED");
//            } else {
//                // Not liked - like it
//                likedDAO.insert(new Liked(productId, userId));
//                System.out.println("✅ ACTION: Inserted like (liked)");
//                resp.getWriter().print("LIKED");
//            }
//            
//            System.out.println("6. Database operation completed successfully");
//            
//        } catch (NumberFormatException e) {
//            System.out.println("❌ ERROR: Invalid product ID format");
//            resp.setStatus(400);
//            resp.getWriter().print("INVALID_ID");
//        }
//        
//        System.out.println("========== CONTROLLER FINISHED ==========\n");
//    }
//}
package controller;

import java.io.IOException;
import dao.LikedDAO;
import entity.Liked;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/liked")
public class LikedController extends HttpServlet {

    private LikedDAO likedDAO = new LikedDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        Long userId = (session != null) ? (Long) session.getAttribute("user_id") : null;

        if (userId == null) {
            resp.setStatus(401);
            resp.getWriter().print("LOGIN_REQUIRED");
            return;
        }

        String productIdStr = req.getParameter("productId");
        if (productIdStr == null || productIdStr.trim().isEmpty()) {
            resp.setStatus(400);
            resp.getWriter().print("NO_PRODUCT_ID");
            return;
        }

        try {
            Long productId = Long.parseLong(productIdStr);

            boolean isAlreadyLiked = likedDAO.isLiked(productId, userId);
            if (isAlreadyLiked) {
                likedDAO.delete(productId, userId);
                resp.getWriter().print("UNLIKED");
            } else {
                likedDAO.insert(new Liked(productId, userId));
                resp.getWriter().print("LIKED");
            }

        } catch (NumberFormatException e) {
            resp.setStatus(400);
            resp.getWriter().print("INVALID_ID");
        }
    }
}
