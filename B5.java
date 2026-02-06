class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public double calculateSalary() {
        return 0;
    }

    public String getName() {
        return name;
    }
}

class OfficeEmployee extends Employee {
    private double baseSalary;

    public OfficeEmployee(String name, double baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }
}

class ProductionEmployee extends Employee {
    private int numOfProducts;
    private double price;

    public ProductionEmployee(String name, int numOfProducts, double price) {
        super(name);
        this.numOfProducts = numOfProducts;
        this.price = price;
    }

    @Override
    public double calculateSalary() {
        return numOfProducts * price;
    }

    public int getNumOfProducts() {
        return numOfProducts;
    }

    public double getPrice() {
        return price;
    }
}

public class B5 {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new OfficeEmployee("Nguyen Van A", 10_000_000);
        employees[1] = new ProductionEmployee("Tran Thi B", 300, 20_000);
        employees[2] = new ProductionEmployee("Le Van C", 150, 30_000);

        double totalSalary = 0;

        System.out.println("Danh sách lương nhân viên:");

        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            double salary = e.calculateSalary();
            totalSalary += salary;

            if (e instanceof OfficeEmployee) {
                System.out.println(
                        (i + 1) + ". " + e.getName() + " (Office) - Lương: " + String.format("%,.0f", salary)
                );
            } else if (e instanceof ProductionEmployee) {
                ProductionEmployee p = (ProductionEmployee) e;
                System.out.println(
                        (i + 1) + ". " + p.getName() + " (Production) - Lương: "
                                + String.format("%,.0f", salary)
                                + " (" + p.getNumOfProducts() + " sản phẩm * "
                                + String.format("%,.0f", p.getPrice()) + ")"
                );
            }
        }

        System.out.println("\n=> TỔNG LƯƠNG CÔNG TY: " + String.format("%,.0f", totalSalary));
    }
}

