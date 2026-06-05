package view;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class ProductForm extends JFrame {

    JTextField txtName;
    JTextField txtPrice;
    JTextField txtQuantity;

    JButton btnAdd;
    JButton btnUpdate;
    JButton btnDelete;

    JTable table;

    DefaultTableModel model;

    int selectedID = -1;

    public ProductForm() {

        setTitle("ShopEasy Cloud");

        setSize(750,500);

        setLayout(null);

        setLocationRelativeTo(null);

        txtName = new JTextField();
        txtPrice = new JTextField();
        txtQuantity = new JTextField();

        txtName.setBounds(20,20,200,30);
        txtPrice.setBounds(230,20,100,30);
        txtQuantity.setBounds(340,20,100,30);

        add(txtName);
        add(txtPrice);
        add(txtQuantity);

        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Sửa");
        btnDelete = new JButton("Xóa");

        btnAdd.setBounds(460,20,80,30);
        btnUpdate.setBounds(550,20,80,30);
        btnDelete.setBounds(640,20,80,30);

        add(btnAdd);
        add(btnUpdate);
        add(btnDelete);

        String[] cols = {
                "ID",
                "Tên sản phẩm",
                "Giá",
                "Số lượng"
        };

        model =
        new DefaultTableModel(cols,0);

        table =
        new JTable(model);

        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBounds(
        20,80,700,350);

        add(scroll);

        refreshTable();

        table.getSelectionModel()
        .addListSelectionListener(e -> {

            int row =
                    table.getSelectedRow();

            if(row >= 0){

                selectedID =
                Integer.parseInt(
                model.getValueAt(row,0)
                .toString());

                txtName.setText(
                model.getValueAt(row,1)
                .toString());

                txtPrice.setText(
                model.getValueAt(row,2)
                .toString());

                txtQuantity.setText(
                model.getValueAt(row,3)
                .toString());
            }
        });

        btnAdd.addActionListener(e -> {

            Product p =
                    new Product();

            p.setProductName(
            txtName.getText());

            p.setPrice(
            Double.parseDouble(
            txtPrice.getText()));

            p.setQuantity(
            Integer.parseInt(
            txtQuantity.getText()));

            new ProductDAO()
            .insertProduct(p);

            refreshTable();
        });

        btnUpdate.addActionListener(e -> {

            Product p =
                    new Product();

            p.setProductID(
            selectedID);

            p.setProductName(
            txtName.getText());

            p.setPrice(
            Double.parseDouble(
            txtPrice.getText()));

            p.setQuantity(
            Integer.parseInt(
            txtQuantity.getText()));

            new ProductDAO()
            .updateProduct(p);

            refreshTable();
        });

        btnDelete.addActionListener(e -> {

            if(selectedID != -1){

                new ProductDAO()
                .deleteProduct(selectedID);

                refreshTable();
            }
        });

        setDefaultCloseOperation(
        JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    private void refreshTable() {

        model.setRowCount(0);

        ArrayList<Product> list =
                new ProductDAO()
                .getAllProducts();

        for(Product p:list){

            model.addRow(
            new Object[]{

                    p.getProductID(),

                    p.getProductName(),

                    p.getPrice(),

                    p.getQuantity()
            });
        }

        txtName.setText("");
        txtPrice.setText("");
        txtQuantity.setText("");

        selectedID = -1;
    }
}