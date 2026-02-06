import java.util.Scanner;

class Employee{
    private String empId;
    private String empName;
    private int empAge;
    private double empSalary;

    public void inputData(Scanner scanner) {

    }
}

public class Btth {
    public static Employee[] arrEmployees = new  Employee[100];
    public static int currentIndex = 0;

    public static void addEmployee(Scanner scanner){
        String empIdRegex = "E\\d{3}";
        arrEmployees[currentIndex] = new Employee();
        arrEmployees[currentIndex].inputData(scanner);
        currentIndex++;
    }
}
