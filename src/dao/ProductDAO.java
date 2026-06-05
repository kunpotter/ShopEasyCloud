package dao;

import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import model.Product;

public class ProductDAO {

    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM Products";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Product p =
                        new Product();

                p.setProductID(
                rs.getInt("ProductID"));

                p.setProductName(
                rs.getString("ProductName"));

                p.setPrice(
                rs.getDouble("Price"));

                p.setQuantity(
                rs.getInt("Quantity"));

                list.add(p);
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public void insertProduct(Product p) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
            "INSERT INTO Products(ProductName,Price,Quantity)"
            + " VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
            1,p.getProductName());

            ps.setDouble(
            2,p.getPrice());

            ps.setInt(
            3,p.getQuantity());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public void updateProduct(Product p) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
            "UPDATE Products "
            + "SET ProductName=?,Price=?,Quantity=? "
            + "WHERE ProductID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
            1,p.getProductName());

            ps.setDouble(
            2,p.getPrice());

            ps.setInt(
            3,p.getQuantity());

            ps.setInt(
            4,p.getProductID());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteProduct(int id) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM Products WHERE ProductID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}