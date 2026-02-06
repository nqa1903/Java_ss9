class Employee {
    protected String name;
    protected double basicSalary;

    public Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    private String department;

    public Manager(String name, double basicSalary, String department) {
        super(name, basicSalary);
        this.department = department;
    }

    public void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Lương cơ bản: " + basicSalary);
        System.out.println("Phòng ban: " + department);
    }
}

public class B3 {
    public static void main(String[] args) {
        Manager manager = new Manager("Nguyễn Văn A", 15000000, "IT");
        manager.displayInfo();
    }
}
