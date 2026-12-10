
import java.util.Scanner;

class Employee {
    int empId;
    String name;
    String address;
    String designation;
    double salary;
    int experience;
    String qualification;

    void getData(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Address: ");
        address = sc.nextLine();

        System.out.print("Enter Designation: ");
        designation = sc.nextLine();

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter Experience (years): ");
        experience = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Qualification: ");
        qualification = sc.nextLine();
    }

    void displayData() {
        System.out.println("\nEmployee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Qualification: " + qualification);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp[] = new Employee[30];

        // Input employee details
        for (int i = 0; i < 30; i++) {
            System.out.println("\nEnter details of Employee " + (i + 1));

            emp[i] = new Employee();
            emp[i].getData(sc);
        }

        // Display employee details
        System.out.println("\n===== EMPLOYEE DETAILS =====");

        for (int i = 0; i < 30; i++) {
            System.out.println("\nEmployee " + (i + 1));
            emp[i].displayData();
        }

        sc.close();
    }
}
