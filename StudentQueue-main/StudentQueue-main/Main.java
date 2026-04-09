//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        StudentQueueManager sm = new StudentQueueManager();
        Scanner sc = new Scanner(System.in);

        // ===== AUTO TEST CASES (10 cases) =====
        sm.add(new Student("S01", "An", 4.5));
        sm.add(new Student("S02", "Binh", 6.0));
        sm.add(new Student("S03", "Chi", 7.0));
        sm.add(new Student("S04", "Dung", 8.5));
        sm.add(new Student("S05", "Em", 9.2));
        sm.add(new Student("S06", "Phong", 5.5));
        sm.add(new Student("S07", "Giang", 6.8));
        sm.add(new Student("S08", "Huy", 7.8));
        sm.add(new Student("S09", "Khanh", 3.9));
        sm.add(new Student("S10", "Linh", 8.9));

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT (ARRAYLIST) =====");
            System.out.println("1. Add student");
            System.out.println("2. Display");
            System.out.println("3. Edit student");
            System.out.println("4. Delete student");
            System.out.println("5. Bubble Sort");
            System.out.println("6. Selection Sort");
            System.out.println("7. Linear Search");
            System.out.println("8. Binary Search");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        String id = sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        sm.add(new Student(id, name, marks));
                        System.out.println("Added successfully!");
                    } catch (Exception e) {
                        System.out.println("Input Error!");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    System.out.println("\nStudent List:");
                    sm.display();
                    break;

                case 3:
                    try {
                        System.out.print("Enter ID to edit: ");
                        String id = sc.nextLine();

                        System.out.print("New Name: ");
                        String name = sc.nextLine();

                        System.out.print("New Marks: ");
                        double marks = sc.nextDouble();

                        sm.edit(id, name, marks);
                        System.out.println("Edited!");
                    } catch (Exception e) {
                        System.out.println("Edit Error!");
                        sc.nextLine();
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    String delId = sc.nextLine();
                    sm.delete(delId);
                    break;

                case 5:
                    System.out.println("\nBubble Sort:");
                    sm.bubbleSort();
                    break;

                case 6:
                    System.out.println("\nSelection Sort:");
                    sm.selectionSort();
                    break;

                case 7:
                    System.out.print("Enter ID to search: ");
                    String searchId = sc.nextLine();
                    sm.linearSearch(searchId);
                    break;

                case 8:
                    try {
                        System.out.print("Enter marks to search: ");
                        double m = sc.nextDouble();
                        sm.binarySearch(m);
                    } catch (Exception e) {
                        System.out.println("Search Error!");
                        sc.nextLine();
                    }
                    break;

                case 9:
                    System.out.println("Exit program!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
