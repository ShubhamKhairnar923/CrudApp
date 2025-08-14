package Crudpackage;

import java.util.List;
import java.util.Scanner;

//import CrudPackage.User;
//import CrudPackage.UserDAO;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 UserDAO dao = new UserDAO();
	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n=== CRUD Menu ===");
	            System.out.println("1. Add User");
	            System.out.println("2. View Users");
	            System.out.println("3. Update User");
	            System.out.println("4. Delete User");
	            System.out.println("5. Exit");
	            System.out.print("Choose an option: ");

	            int choice = sc.nextInt();
	            sc.nextLine(); // clear buffer

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Enter Email: ");
	                    String email = sc.nextLine();
	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();
	                    dao.addUser(new User(name, email, age));
	                    break;

	                case 2:
	                    List<User> users = dao.getAllUsers();
	                    for (User u : users) {
	                        System.out.println(u.getId() + " | " + u.getName() + " | " + u.getEmail() + " | " + u.getAge());
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter User ID to update: ");
	                    int idUp = sc.nextInt(); sc.nextLine();
	                    System.out.print("Enter New Name: ");
	                    String newName = sc.nextLine();
	                    System.out.print("Enter New Email: ");
	                    String newEmail = sc.nextLine();
	                    System.out.print("Enter New Age: ");
	                    int newAge = sc.nextInt();
	                    dao.updateUser(new User(idUp, newName, newEmail, newAge));
	                    break;

	                case 4:
	                    System.out.print("Enter User ID to delete: ");
	                    int idDel = sc.nextInt();
	                    dao.deleteUser(idDel);
	                    break;

	                case 5:
	                    System.out.println("Exiting...");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }

	}

}
