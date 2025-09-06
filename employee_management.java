import java.util.ArrayList;

abstract class Employees {
    private String name;
    private int id;
    
    public Employees(String name, int id) {
        this.name = name;
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getID() {
        return id;
    }
    
    public abstract double calculateSalary();
    
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + calculateSalary();
    }
} 

class FullTimeEmployee extends Employees {
    private double monthlySalary;
    
    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }
    
    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employees {
    private double hourlyRate;
    private int hoursWorked;
    
    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

class Payroll {
    private ArrayList<Employees> employeeList;
    
    public Payroll() {
        employeeList = new ArrayList<>();
    }
    
    public void addEmployee(Employees employee) {
        employeeList.add(employee);
    }
    
    public void removeEmployee(int id) {
        Employees employeeToRemove = null;
        for (Employees employee : employeeList) {
            if (employee.getID() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if (employeeToRemove != null) {
            employeeList.remove(employeeToRemove);
        }
    }
    
    public void displayEmployees() {
        for (Employees employee : employeeList) {
            System.out.println(employee);
        }
    }
}

class Main {
    public static void main(String[] args) {
        Payroll payroll = new Payroll();
        
        // Create employees
        FullTimeEmployee ftEmployee = new FullTimeEmployee("John Doe", 1, 5000.0);
        PartTimeEmployee ptEmployee = new PartTimeEmployee("Jane Smith", 2, 20.0, 80);
        
        // Add employees to payroll
        payroll.addEmployee(ftEmployee);
        payroll.addEmployee(ptEmployee);
        
        // Display all employees
        System.out.println("All Employees:");
        payroll.displayEmployees();
        
        // Remove an employee
        payroll.removeEmployee(1);
        
        System.out.println("\nAfter removing employee with ID 1:");
        payroll.displayEmployees();
    }
}