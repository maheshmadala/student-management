package org.example;

import org.example.model.Student;
import org.example.service.StudentService;
import org.example.service.StudentServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentServiceImpl();

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Update");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // important

            switch (choice) {

                case 1:
                    Student s = new Student();

                    System.out.print("Name: ");
                    s.setName(sc.nextLine());

                    System.out.print("Email: ");
                    s.setEmail(sc.nextLine());

                    System.out.print("Phone: ");
                    s.setPhone(sc.nextLine());

                    System.out.print("Course: ");
                    s.setCourse(sc.nextLine());

                    service.addStudent(s);
                    break;

                case 2:
                    List<Student> list = service.getAllStudents();
                    for (Student st : list) {
                        System.out.println(st.getId() + " " + st.getName() +
                                " " + st.getEmail() + " " +
                                st.getPhone() + " " + st.getCourse());
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    service.deleteStudent(id);
                    break;

                case 4:
                    System.out.print("Enter name to search: ");
                    String name = sc.next();
                    List<Student> result = service.searchStudent(name);

                    for (Student st : result) {
                        System.out.println(st.getId() + " " + st.getName());
                    }
                    break;
                case 5:
                    System.out.print("Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Email: ");
                    String email = sc.nextLine();

                    System.out.print("New Phone: ");
                    String phone = sc.nextLine();

                    service.updateStudent(updateId, email, phone);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
