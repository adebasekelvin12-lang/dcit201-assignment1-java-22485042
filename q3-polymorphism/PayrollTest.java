// Name: Adebase Kelvin Awinsongya | Student ID: 22485042 | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Dr. Kwabena Osei", "STF-001", 6500.00),
            new HourlyEmployee("Abena Mensah", "STF-002", 25.00, 172),
            new CommissionEmployee("Yaw Boateng", "STF-003", 2000.00, 30000.00, 0.08),
            new Intern("Efua Darko", "INT-004")
        };

        System.out.println("--- Staff Payroll ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.printf("%nDefault Bonus (10%%) for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2], 15.0));

        System.out.println("\n--- Staff Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}