import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= Payroll System Menu =========");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Add Intern");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Calculate Total Payroll");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String ftName = sc.next();
                    System.out.print("Enter ID: ");
                    int ftId = sc.nextInt();
                    System.out.print("Enter Monthly Salary: ");
                    double salary = sc.nextDouble();
                    payrollSystem.addEmployee(new FullTimeEmployee(ftName, ftId, salary));
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    String ptName = sc.next();
                    System.out.print("Enter ID: ");
                    int ptId = sc.nextInt();
                    System.out.print("Enter Hours Worked: ");
                    int hours = sc.nextInt();
                    System.out.print("Enter Hourly Rate: ");
                    double rate = sc.nextDouble();
                    payrollSystem.addEmployee(new PartTimeEmployee(ptName, ptId, hours, rate));
                    break;

                case 3:
                    System.out.print("Enter Name: ");
                    String iName = sc.next();
                    System.out.print("Enter ID: ");
                    int iId = sc.nextInt();
                    System.out.print("Enter Stipend: ");
                    double stipend = sc.nextDouble();
                    payrollSystem.addEmployee(new Intern(iName, iId, stipend));
                    break;

                case 4:
                    System.out.print("Enter Employee ID to remove: ");
                    int removeId = sc.nextInt();
                    payrollSystem.removeEmployee(removeId);
                    break;

                case 5:
                    payrollSystem.displayEmployees();
                    break;

                case 6:
                    payrollSystem.calculateTotalPayroll();
                    break;

                case 7:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
