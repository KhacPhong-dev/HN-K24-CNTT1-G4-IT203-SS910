abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Phương thức trừu tượng
    public abstract double calculateSalary();

    // Phương thức hiển thị thông tin chung
    public void displayInfo() {
        System.out.println("Nhân viên: " + name);
        System.out.println("Lương cơ bản: " + baseSalary);
    }
}
interface BonusCalculator {
    double getBonus();
}
class OfficeStaff extends Employee {

    public OfficeStaff(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary; // Không có bonus
    }
}
class Manager extends Employee implements BonusCalculator {

    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + getBonus();
    }
}
public class Ex_05 {
    public static void main(String[] args) {

        Employee staff = new OfficeStaff("Nguyễn Văn A", 8000);
        Employee manager = new Manager("Trần Thị B", 12000, 3000);

        System.out.println("=== BẢNG LƯƠNG ===");

        // Office Staff
        staff.displayInfo();
        System.out.println("Thưởng: Không có");
        System.out.println("Tổng lương: " + staff.calculateSalary());
        System.out.println();

        // Manager
        manager.displayInfo();
        if (manager instanceof BonusCalculator) {
            double bonus = ((BonusCalculator) manager).getBonus();
            System.out.println("Thưởng: " + bonus);
        }
        System.out.println("Tổng lương: " + manager.calculateSalary());
    }
}
