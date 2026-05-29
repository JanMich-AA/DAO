import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WarehouseApp extends JFrame {

    private final ProductDAO dao = new ProductDAO();

    private JTable table;

    private DefaultTableModel tableModel;

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtQuantity;
    private JTextField txtPrice;

    private JLabel lblTotalValue;


    public WarehouseApp() {

        setTitle("System Zarządzania Magazynem");

        setSize(850, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));


        String[] columns = {
                "ID",
                "Nazwa",
                "Ilość",
                "Cena"
        };

        tableModel = new DefaultTableModel(columns, 0);

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);


        JPanel inputPanel = new JPanel();

        inputPanel.setLayout(new GridLayout(2, 4, 5, 5));

        inputPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );


        JLabel lblId = new JLabel("ID:");
        JLabel lblName = new JLabel("Nazwa:");
        JLabel lblQuantity = new JLabel("Ilość:");
        JLabel lblPrice = new JLabel("Cena:");

        inputPanel.add(lblId);
        inputPanel.add(lblName);
        inputPanel.add(lblQuantity);
        inputPanel.add(lblPrice);


        txtId = new JTextField();

        txtName = new JTextField();

        txtQuantity = new JTextField();

        txtPrice = new JTextField();


        inputPanel.add(txtId);
        inputPanel.add(txtName);
        inputPanel.add(txtQuantity);
        inputPanel.add(txtPrice);


        JPanel bottomPanel = new JPanel();

        bottomPanel.setLayout(new BorderLayout(10, 10));

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 10)
        );


        JButton btnAdd = new JButton("Dodaj");

        lblTotalValue = new JLabel();

        lblTotalValue.setText("Łączna wartość magazynu: 0.00 zł");

        Font font = new Font("Arial", Font.BOLD, 14);

        lblTotalValue.setFont(font);


        bottomPanel.add(inputPanel, BorderLayout.CENTER);

        bottomPanel.add(btnAdd, BorderLayout.EAST);

        bottomPanel.add(lblTotalValue, BorderLayout.SOUTH);


        add(bottomPanel, BorderLayout.SOUTH);


        btnAdd.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(txtId.getText());

                    String name = txtName.getText();

                    int quantity = Integer.parseInt(
                            txtQuantity.getText()
                    );

                    double price = Double.parseDouble(
                            txtPrice.getText()
                    );


                    Product product =
                            new Product(id, name, quantity, price);

                    dao.addProduct(product);


                    refreshTable();

                    double totalValue = dao.getTotalValue();

                    lblTotalValue.setText(
                            String.format(
                                    "Łączna wartość magazynu: %.2f zł",
                                    totalValue
                            )
                    );

                    clearFields();

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            WarehouseApp.this,
                            "Wprowadź poprawne dane liczbowe!",
                            "Błąd danych",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }


    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Product p : dao.getProducts()) {

            Object[] row = {
                    p.getId(),
                    p.getName(),
                    p.getQuantity(),
                    p.getPrice()
            };

            tableModel.addRow(row);
        }
    }


    private void clearFields() {

        txtId.setText("");

        txtName.setText("");

        txtQuantity.setText("");

        txtPrice.setText("");
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                WarehouseApp app = new WarehouseApp();

                app.setVisible(true);
            }
        });
    }
}