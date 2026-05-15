package Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProductDAO;
import model.Product;

@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // Get form values
            String name = request.getParameter("productName");
            String category = request.getParameter("category");

            double price = Double.parseDouble(
                    request.getParameter("price"));

            int quantity = Integer.parseInt(
                    request.getParameter("quantity"));

            // Create product object
            Product p = new Product();

            p.setProductName(name);
            p.setCategory(category);
            p.setPrice(price);
            p.setQuantity(quantity);

            // Save product
            ProductDAO dao = new ProductDAO();

            dao.addProduct(p);

            // Redirect
            response.sendRedirect("DisplayProductsServlet");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println("Error Adding Product");
        }
    }
}