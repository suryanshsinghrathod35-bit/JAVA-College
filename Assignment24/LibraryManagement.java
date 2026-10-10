import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LibraryManagement {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    static JTextField tfId = new JTextField();
    static JTextField tfTitle = new JTextField();
    static JTextField tfAuthor = new JTextField();
    static JTextField tfQty = new JTextField();

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    static void clearFields() {
        tfId.setText("");
        tfTitle.setText("");
        tfAuthor.setText("");
        tfQty.setText("");
    }

    // READ: reload all books into the table
    static void loadBooks(DefaultTableModel model) {
        model.setRowCount(0);
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM library_book ORDER BY book_id")) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("quantity")});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Load failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Library Management System");

        JLabel lblId = new JLabel("Book ID:");
        JLabel lblTitle = new JLabel("Title:");
        JLabel lblAuthor = new JLabel("Author:");
        JLabel lblQty = new JLabel("Quantity:");

        lblId.setBounds(20, 20, 80, 25);
        lblTitle.setBounds(20, 55, 80, 25);
        lblAuthor.setBounds(20, 90, 80, 25);
        lblQty.setBounds(20, 125, 80, 25);

        tfId.setBounds(110, 20, 220, 25);
        tfTitle.setBounds(110, 55, 220, 25);
        tfAuthor.setBounds(110, 90, 220, 25);
        tfQty.setBounds(110, 125, 220, 25);

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        btnAdd.setBounds(20, 170, 100, 30);
        btnUpdate.setBounds(135, 170, 100, 30);
        btnDelete.setBounds(250, 170, 100, 30);
        btnClear.setBounds(365, 170, 100, 30);

        String[] columns = {"Book ID", "Title", "Author", "Quantity"};
        final DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        final JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 215, 540, 280);

        loadBooks(model);

        // ADD
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql = "INSERT INTO library_book (book_id, title, author, quantity) VALUES (?, ?, ?, ?)";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, Integer.parseInt(tfId.getText().trim()));
                    ps.setString(2, tfTitle.getText().trim());
                    ps.setString(3, tfAuthor.getText().trim());
                    ps.setInt(4, Integer.parseInt(tfQty.getText().trim()));
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Book added.");
                    loadBooks(model);
                    clearFields();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Book ID and Quantity must be numbers.");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Add failed: " + ex.getMessage());
                }
            }
        });

        // UPDATE
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql = "UPDATE library_book SET title = ?, author = ?, quantity = ? WHERE book_id = ?";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, tfTitle.getText().trim());
                    ps.setString(2, tfAuthor.getText().trim());
                    ps.setInt(3, Integer.parseInt(tfQty.getText().trim()));
                    ps.setInt(4, Integer.parseInt(tfId.getText().trim()));
                    int rows = ps.executeUpdate();
                    JOptionPane.showMessageDialog(null,
                            rows > 0 ? "Book updated." : "No book found with this ID.");
                    loadBooks(model);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Book ID and Quantity must be numbers.");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Update failed: " + ex.getMessage());
                }
            }
        });

        // DELETE
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql = "DELETE FROM library_book WHERE book_id = ?";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, Integer.parseInt(tfId.getText().trim()));
                    int rows = ps.executeUpdate();
                    JOptionPane.showMessageDialog(null,
                            rows > 0 ? "Book deleted." : "No book found with this ID.");
                    loadBooks(model);
                    clearFields();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Enter a valid Book ID.");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Delete failed: " + ex.getMessage());
                }
            }
        });

        // CLEAR
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        // Click a table row to fill the text fields
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    tfId.setText(model.getValueAt(row, 0).toString());
                    tfTitle.setText(model.getValueAt(row, 1).toString());
                    tfAuthor.setText(model.getValueAt(row, 2).toString());
                    tfQty.setText(model.getValueAt(row, 3).toString());
                }
            }
        });

        frame.add(lblId);
        frame.add(tfId);
        frame.add(lblTitle);
        frame.add(tfTitle);
        frame.add(lblAuthor);
        frame.add(tfAuthor);
        frame.add(lblQty);
        frame.add(tfQty);
        frame.add(btnAdd);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnClear);
        frame.add(scroll);

        frame.setSize(600, 560);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}