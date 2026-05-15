package Servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProductDAO;
import model.Product;

@WebServlet("/DisplayProductsServlet")
public class DisplayProductsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        ProductDAO dao = new ProductDAO();

        List<Product> list = dao.getAllProducts();

        // DEBUG CHECK
        System.out.println("LIST SIZE = " + list.size());

        request.setAttribute("list", list);

        RequestDispatcher rd =
                request.getRequestDispatcher("productdisplay.jsp");

        rd.forward(request, response);
    }
}