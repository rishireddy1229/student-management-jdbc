import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.println("Select the Operation you want to perform");
            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> {

                    int id;
                    while (true) {
                        System.out.print("ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        if (id > 0) break;
                        System.out.println("❌ ID must be positive");
                    }

                    String name;
                    while (true) {
                        System.out.print("Name: ");
                        name = sc.nextLine();

                        if (!name.trim().isEmpty()) break;
                        System.out.println("❌ Name cannot be empty");
                    }

                    String roll;
                    while (true) {
                        System.out.print("Roll: ");
                        roll = sc.nextLine();

                        if (!roll.trim().isEmpty()) break;
                        System.out.println("❌ Roll cannot be empty");
                    }

                    long phone;
                    while (true) {
                        System.out.print("Phone: ");
                        phone = sc.nextLong();
                        sc.nextLine();

                        if (String.valueOf(phone).length() == 10) break;
                        System.out.println("❌ Phone must be 10 digits");
                    }

                    String email;
                    while (true) {
                        System.out.print("Email: ");
                        email = sc.nextLine();

                        if (email.contains("@") && email.contains(".")) break;
                        System.out.println("❌ Invalid email");
                    }

                    String branch;
                    while (true) {
                        System.out.print("Branch: ");
                        branch = sc.nextLine();

                        if (!branch.trim().isEmpty()) break;
                        System.out.println("❌ Branch cannot be empty");
                    }

                    dao.addStudent(new Student(id, name, roll, phone, email, branch));
                }

                case 2 -> dao.viewStudents();

                case 3 -> {
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String newName = sc.nextLine();

                    dao.updateStudent(uid, newName);
                }

                case 4 -> {
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();

                    dao.deleteStudent(did);
                }

                case 5 -> {
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();

                    dao.searchStudent(sid);
                }

                case 6 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
            }
        
        }
    }
}