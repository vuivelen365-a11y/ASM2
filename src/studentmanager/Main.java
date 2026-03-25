package studentmanager;

import java.util.Scanner;

// ===== MAIN =====
public class Main {

    public static void main(String[] args) {

        StudentManager sm = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {

            // ===== MENU =====
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Display List");
            System.out.println("5. Bubble Sort");
            System.out.println("6. Quick Sort");
            System.out.println("7. Linear Search");
            System.out.println("8. Binary Search");
            System.out.println("0. Exit");

            int choice;

            // ===== TRY-CATCH =====
            try {
                System.out.print("Choose: ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:
                    try {
                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        sm.add(new Student(id, name, marks));
                    } catch (Exception e) {
                        System.out.println("Input error!");
                    }
                    break;

                case 2:
                    try {
                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("New Name: ");
                        String name = sc.nextLine();

                        System.out.print("New Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        sm.edit(id, name, marks);
                    } catch (Exception e) {
                        System.out.println("Input error!");
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    sm.delete(sc.nextLine());
                    break;

                case 4:
                    sm.display();
                    break;

                case 5:
                    sm.bubbleSort();
                    break;

                case 6:
                    sm.quickSort(0, sm.list.size() - 1);
                    System.out.println("Sorted by Quick Sort!");
                    break;

                case 7:
                    System.out.print("Name: ");
                    Student s1 = sm.linearSearch(sc.nextLine());
                    System.out.println(s1 != null ? s1 : "Not found!");
                    break;

                case 8:
                    try {
                        System.out.print("Marks: ");
                        double m = Double.parseDouble(sc.nextLine());
                        Student s2 = sm.binarySearch(m);
                        System.out.println(s2 != null ? s2 : "Not found!");
                    } catch (Exception e) {
                        System.out.println("Input error!");
                    }
                    break;

                case 0:
                    System.out.println("Bye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}