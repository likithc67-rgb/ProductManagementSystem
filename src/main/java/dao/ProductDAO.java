package dao;

import java.sql.*;
import java.util.*;
import model.Product;

public class ProductDAO {

    // ADD PRODUCT
    public void addProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO product(productName, category, price, quantity) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DISPLAY PRODUCTS
    public List<Product> getAllProducts() {

        List<Product> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM product");

            while (rs.next()) {

                Product p = new Product();

                p.setProductId(rs.getInt("productId"));
                p.setProductName(rs.getString("productName"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));

                list.add(p);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE PRODUCT
    public void deleteProduct(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM product WHERE productId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE PRODUCT
    public void updateProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE product SET productName=?, category=?, price=?, quantity=? WHERE productId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());
            ps.setInt(5, p.getProductId());

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // PRODUCTS BY PRICE
    public List<Product> getProductsByPrice(double price) {

        List<Product> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM product WHERE price > ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, price);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product p = new Product();

                p.setProductId(rs.getInt("productId"));
                p.setProductName(rs.getString("productName"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));

                list.add(p);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // PRODUCTS BY CATEGORY
    public List<Product> getProductsByCategory(String category) {

        List<Product> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM product WHERE category=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product p = new Product();

                p.setProductId(rs.getInt("productId"));
                p.setProductName(rs.getString("productName"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));

                list.add(p);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // TOP PRODUCTS
    public List<Product> getTopProducts(int n) {

        List<Product> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM product ORDER BY quantity DESC LIMIT ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, n);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product p = new Product();

                p.setProductId(rs.getInt("productId"));
                p.setProductName(rs.getString("productName"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));

                list.add(p);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}