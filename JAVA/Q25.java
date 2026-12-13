import java.awt.*; 
import javax.swing.*; 
import javax.swing.table.DefaultTableModel; 
import javax.swing.table.TableModel; 
import java.sql.*; 
 
public class Q25{ 
    public static void main(String[] args) { 
        try { 
            MyDB db = new MyDB(); 
            db.executeUpdate("CREATE TABLE IF NOT EXISTS 
EMPLOYEE (\r\n" + // 
                    "    ID INT PRIMARY KEY NOT NULL 
AUTO_INCREMENT,\r\n" + // 
                    "    NAME VARCHAR(50),\r\n" + // 
                    "    CODE VARCHAR(50),\r\n" + // 
                    "    DESIGNATION VARCHAR(50),\r\n" + // 
                    "    SALARY INT\r\n" + // 
                    ");"); 
            new App(db); 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
} 
 
class App extends JFrame { 
    MyDB db; 
 
    public App(MyDB db) { 
        this.db = db; 
        setTitle("My App"); 
        setSize(400, 400); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLayout(new BorderLayout()); 
 
        JPanel buttonPanel = new JPanel(); 
 
        buttonPanel.setLayout(new GridLayout(5, 1)); 
 
        buttonPanel.add(new JPanel()); 
        JButton addEmployeeButton = new JButton("Add Employee"); 
        addEmployeeButton.addActionListener(e -> new 
AddEmployee(this.db)); 
        buttonPanel.add(addEmployeeButton); 
        buttonPanel.add(new JPanel()); 
        JButton viewEmployeeButton = new JButton("View Employee"); 
        viewEmployeeButton.addActionListener(e -> new 
AllEmployees(this.db)); 
        buttonPanel.add(viewEmployeeButton); 
        buttonPanel.add(new JPanel()); 
 
        add(new JPanel(), BorderLayout.NORTH); 
        add(new JPanel(), BorderLayout.EAST); 
        add(new JPanel(), BorderLayout.WEST); 
        add(buttonPanel, BorderLayout.CENTER); 
        add(new JPanel(), BorderLayout.SOUTH); 
        this.pack(); 
        setVisible(true); 
    } 
} 
 
class AllEmployees extends JFrame { 
    MyDB db; 
 
    public AllEmployees(MyDB db) { 
        this.db = db; 
        setTitle("All Employees"); 
        setSize(400, 400); 
        setLayout(new BorderLayout()); 
 
        try { 
            ResultSet rs = db.executeQuery("SELECT * FROM 
EMPLOYEE"); 
            JTable table = new JTable(buildTableModel(rs)); 
            add(new JScrollPane(table), BorderLayout.CENTER); 
        } catch (SQLException e) { 
            e.printStackTrace(); 
        } 
 
        setVisible(true); 
    } 
 
    private TableModel buildTableModel(ResultSet rs) throws 
SQLException { 
        ResultSetMetaData metaData = rs.getMetaData(); 
        int columnCount = metaData.getColumnCount(); 
 
        String[] columnNames = new String[columnCount]; 
        for (int i = 1; i <= columnCount; i++) { 
            columnNames[i - 1] = metaData.getColumnName(i); 
        } 
 
        Object[][] data = new Object[100][columnCount]; 
        for (int row = 0; rs.next(); row++) 
            for (int col = 0; col < columnCount; col++) 
                data[row][col] = rs.getObject(col + 1); 
        return new DefaultTableModel(data, columnNames); 
    } 
 
} 
 
class AddEmployee extends JFrame { 
    MyDB db; 
    JTextField nameField, codeField, designationField, salaryField; 
 
    public AddEmployee(MyDB db) { 
        setTitle("Add Employee"); 
        setSize(400, 400); 
        setLayout(new BorderLayout()); 
 
        JPanel mainPanel = new JPanel(); 
        mainPanel.setLayout(new GridLayout(5, 2)); 
        mainPanel.add(new JLabel("Name")); 
        nameField = new JTextField(""); 
        mainPanel.add(nameField); 
 
        mainPanel.add(new JLabel("Code")); 
        codeField = new JTextField(""); 
        mainPanel.add(codeField); 
 
        mainPanel.add(new JLabel("Designation")); 
        designationField = new JTextField(""); 
        mainPanel.add(designationField); 
 
        mainPanel.add(new JLabel("Salary")); 
        salaryField = new JTextField(""); 
        mainPanel.add(salaryField); 
 
        add(new JPanel(), BorderLayout.NORTH); 
        add(new JPanel(), BorderLayout.EAST); 
        add(new JPanel(), BorderLayout.WEST); 
        add(mainPanel, BorderLayout.CENTER); 
 
        JPanel buttonPanel = new JPanel(); 
        JButton submitButton = new JButton("Submit"); 
        submitButton.addActionListener(e -> { 
            try { 
                Integer.parseInt(salaryField.getText()); 
            } catch (NumberFormatException e1) { 
                JOptionPane.showMessageDialog(this, "Salary should be a 
number"); 
                return; 
            } 
            try { 
                db.executeUpdate( 
                        "INSERT INTO EMPLOYEE (NAME, CODE, 
DESIGNATION, SALARY) VALUES ('" + nameField.getText() 
                                + "', '" + codeField.getText() + "', '" + 
designationField.getText() + "', " 
                                + salaryField.getText() 
                                + ");"); 
                JOptionPane.showMessageDialog(this, "Employee added 
successfully"); 
            } catch (SQLException e1) { 
                e1.printStackTrace(); 
                JOptionPane.showMessageDialog(this, "Error adding 
employee"); 
            } 
        }); 
        buttonPanel.add(submitButton); 
        JButton resetButton = new JButton("Reset"); 
        resetButton.addActionListener(e -> { 
            nameField.setText(""); 
            codeField.setText(""); 
            designationField.setText(""); 
            salaryField.setText(""); 
        }); 
        buttonPanel.add(resetButton); 
        JButton cancelButton = new JButton("Cancel"); 
        cancelButton.addActionListener(e -> { 
            this.dispose(); 
        }); 
        buttonPanel.add(cancelButton); 
        add(buttonPanel, BorderLayout.SOUTH); 
        this.pack(); 
        setVisible(true); 
    } 
} 
 
class MyDB { 
    Connection connection; 
 
    public MyDB() throws ClassNotFoundException, SQLException { 
        Class.forName("com.mysql.cj.jdbc.Driver"); 
        connection = 
DriverManager.getConnection("jdbc:mysql://localhost:3306/db", "root", 
"root"); 
    } 
 
    public ResultSet executeQuery(String queryString) throws 
SQLException { 
        Statement statement = connection.createStatement(); 
        return statement.executeQuery(queryString); 
    } 
 
    public int executeUpdate(String updateString) throws SQLException { 
        Statement statement = connection.createStatement(); 
        return statement.executeUpdate(updateString); 
    } 
 
    protected void finalize() throws Throwable { 
        connection.commit(); 
        connection.close(); 
} 
} 