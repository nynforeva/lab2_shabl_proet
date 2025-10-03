import java.util.ArrayList;
import java.util.List;

abstract class Staff {
    protected String fullName;
    protected int staffId;
    protected String role;

    public Staff(String fullName, int staffId, String role) {
        this.fullName = fullName;
        this.staffId = staffId;
        this.role = role;
    }

    public abstract double getSalary();

    public void printInfo() {
        System.out.print("ID: " + staffId + " | ФИО: " + fullName + " | Должность: " + role);
    }
}

class Technician extends Staff {
    private double ratePerHour;
    private int totalHours;

    public Technician(String fullName, int staffId, double ratePerHour, int totalHours) {
        super(fullName, staffId, "Рабочий");
        this.ratePerHour = ratePerHour;
        this.totalHours = totalHours;
    }

    @Override
    public double getSalary() {
        return ratePerHour * totalHours;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println(" | Отработано часов: " + totalHours +
                " | Ставка: " + ratePerHour +
                " | Начислено: " + getSalary());
    }
}

class Supervisor extends Staff {
    private double fixedPay;
    private double extraBonus;

    public Supervisor(String fullName, int staffId, double fixedPay, double extraBonus) {
        super(fullName, staffId, "Менеджер");
        this.fixedPay = fixedPay;
        this.extraBonus = extraBonus;
    }

    @Override
    public double getSalary() {
        return fixedPay + extraBonus;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println(" | Оклад: " + fixedPay +
                " | Премия: " + extraBonus +
                " | Начислено: " + getSalary());
    }
}

class StaffRegistry {
    private List<Staff> staffList = new ArrayList<>();

    public void hire(Staff s) {
        staffList.add(s);
    }

    public void showAllStaff() {
        System.out.println("\nТекущий список сотрудников:");
        for (Staff s : staffList) {
            s.printInfo(); 
        }
    }
}

class PayrollApp {
    public static void main(String[] args) {
        StaffRegistry registry = new StaffRegistry();

        registry.hire(new Technician("Женис Сидоров", 101, 480.0, 165));
        registry.hire(new Technician("Кожа Сумаевна", 102, 520.0, 150));
        registry.hire(new Supervisor("Анна Серкебаева", 201, 85000.0, 12000.0));
        registry.hire(new Supervisor("Марина Айтбаева", 202, 92000.0, 18000.0));

        registry.showAllStaff();
    }
}
