package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		// REGISTRATION AND EMPLOYEE ID VALIDATION
		System.out.print("How many Employees do you have? ");
		int n = sc.nextInt();

		List<Employee> list = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			System.out.println(" ");
			System.out.println("Employee #" + (i + 1) + ":");
			System.out.println(" ");
			System.out.print("Id: ");
			int id = sc.nextInt();
			while (validaId(list, id) != -1) {
				System.out.print("This Id already exists. Try another Id: ");
				id = sc.nextInt();
			}
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.println("Salary: ");
			double salary = sc.nextDouble();
			list.add(new Employee(id, name, salary));
		}
		// PERCENTAGE INCREASE THROUGH EMPLOYEE ID
		System.out.println("");
		System.out.println("What employee ID that will have salary increase? ");
		int id = sc.nextInt();
		if (validaId(list, id) == -1) {
			System.out.println("This Id does not exist!");
		} else {
			System.out.print("Enter the percentage: ");
			double percentage = sc.nextDouble();
			list.get(validaId(list, id)).increaseSalary(percentage);
		}
		//PRINT LIST OF EMPLOYEES
		System.out.println(" ");
		System.out.println("List of employees: ");
		for (Employee emp : list) {
			System.out.println(emp);
		}

		sc.close();
	}

	public static int validaId(List<Employee> list, int id) {
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getId() == id) {
				return i;
			}
		}
		return -1;
	}
}
