import java.util.Scanner;

// Custom exception for invalid employee name
class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}

// Custom exception for invalid employee ID
class InvalidEmployeeIdException extends Exception {
    public InvalidEmployeeIdException(String message) {
        super(message);
    }
}

// Custom exception for invalid department ID
class InvalidDeptIdException extends Exception {
    public InvalidDeptIdException(String message) {
        super(message);
    }
}

public class EmployeeDetails {
    private int employeeId;
    private String employeeName;
    private int deptId;

    public EmployeeDetails(int employeeId, String employeeName, int deptId)
            throws InvalidEmployeeIdException, InvalidNameException, InvalidDeptIdException {
        setEmployeeId(employeeId);
        setEmployeeName(employeeName);
        setDeptId(deptId);
    }

    public void setEmployeeId(int employeeId) throws InvalidEmployeeIdException {
        if (employeeId < 2001 || employeeId > 5001) {
            throw new InvalidEmployeeIdException("Employee ID must be between 2001 and 5001");
        }
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) throws InvalidNameException {
        if (employeeName == null || employeeName.isEmpty()) {
            throw new InvalidNameException("Employee name cannot be empty");
        }
        if (!Character.isUpperCase(employeeName.charAt(0))) {
            throw new InvalidNameException("First letter of employee name must be capital");
        }
        this.employeeName = employeeName;
    }

    public void setDeptId(int deptId) throws InvalidDeptIdException {
        if (deptId < 1 || deptId > 5) {
            throw new InvalidDeptIdException("Department ID must be between 1 and 5");
        }
        this.deptId = deptId;
    }

    @Override
    public String toString() {
        return "Employee Details:\n" +
                "Employee ID: " + employeeId + "\n" +
                "Employee Name: " + employeeName + "\n" +
                "Department ID: " + deptId;
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Department ID: ");
            int dept = Integer.parseInt(scanner.nextLine());

            EmployeeDetails employee = new EmployeeDetails(id, name, dept);
            System.out.println(employee);

        } catch (InvalidEmployeeIdException | InvalidNameException | InvalidDeptIdException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Please enter valid numeric values for Employee ID and Department ID.");
        }
    }
}
