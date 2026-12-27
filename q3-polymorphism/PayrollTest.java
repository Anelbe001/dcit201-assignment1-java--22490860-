// Name: Benjamin Adjei-Duah Nelson | Student ID: <22490860> | Question 3public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Kofi Owusu", "ST001", 4500.0),
                new HourlyEmployee("Abena Sarpong", "ST002", 25.0, 170),
                new CommissionEmployee("Yaw Manu", "ST003", 2000.0, 15000.0, 0.05),
                new Intern("Efua Darko", "IN001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

