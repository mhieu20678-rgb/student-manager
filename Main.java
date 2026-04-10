import java.util.*;

// 1. Lớp Student
class Student {
    String id;
    String name;
    double marks;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5s | Name: %-15s | Marks: %.1f", id, name, marks);
    }
}

// 2. Lớp Main
public class Main {
    static List<Student> studentList = new ArrayList<>();
    static Stack<Student> deletedStack = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu
        studentList.add(new Student("S03", "Nguyen Van Anh", 8.5));
        studentList.add(new Student("S01", "Tran Dai", 7.0));
        studentList.add(new Student("S02", "Van Nam", 9.0));

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Bubble Sort (Marks Desc)");
            System.out.println("5. Selection Sort (ID Asc)");
            System.out.println("6. Linear Search (By Name)");
            System.out.println("7. Binary Search (By ID)");
            System.out.println("8. Undo Delete");
            System.out.println("9. Display All");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> editStudent();
                    case 3 -> deleteStudent();
                    case 4 -> bubbleSort();
                    case 5 -> selectionSort();
                    case 6 -> linearSearch();
                    case 7 -> binarySearch();
                    case 8 -> undoDelete();
                    case 9 -> display();
                    case 0 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: Please enter a number!");
            }
        }
    }

    // --- ADD STUDENT (ĐÃ FIX LỖI) ---
    static void addStudent() {
        String id, name;
        double marks;

        // Nhập ID + kiểm tra trùng
        while (true) {
            System.out.print("Enter ID: ");
            id = sc.nextLine();

            boolean exists = false;
            for (Student s : studentList) {
                if (s.id.equalsIgnoreCase(id)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("Error: ID already exists!");
            } else if (id.trim().isEmpty()) {
                System.out.println("Error: ID cannot be empty!");
            } else {
                break;
            }
        }
        // Nhập Name (không chứa số)
        while (true) {
            System.out.print("Enter Name: ");
            name = sc.nextLine();

            if (name.matches(".*\\d.*")) {
                System.out.println("Error: Name cannot contain numbers!");
            } else if (name.trim().isEmpty()) {
                System.out.println("Error: Name cannot be empty!");
            } else {
                break;
            }
        }
        // Nhập Marks (0–10 + try catch)
        while (true) {
            try {
                System.out.print("Enter Marks (0-10): ");
                marks = Double.parseDouble(sc.nextLine());

                if (marks < 0 || marks > 10) {
                    System.out.println("Error: Marks must be between 0 and 10!");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Marks must be a number!");
            }
        }
        studentList.add(new Student(id, name, marks));
        System.out.println("Added successfully!");
    }

    // --- EDIT ---
    static void editStudent() {
        System.out.print("Enter ID to edit: ");
        String id = sc.nextLine();

        for (Student s : studentList) {
            if (s.id.equalsIgnoreCase(id)) {

                // sửa name
                while (true) {
                    System.out.print("New Name: ");
                    String name = sc.nextLine();

                    if (name.matches(".*\\d.*")) {
                        System.out.println("Error: Name cannot contain numbers!");
                    } else if (name.trim().isEmpty()) {
                        System.out.println("Error: Name cannot be empty!");
                    } else {
                        s.name = name;
                        break;
                    }
                }

                // sửa marks
                while (true) {
                    try {
                        System.out.print("New Marks (0-10): ");
                        double marks = Double.parseDouble(sc.nextLine());

                        if (marks < 0 || marks > 10) {
                            System.out.println("Error: Marks must be 0-10!");
                        } else {
                            s.marks = marks;
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println("Error: Invalid number!");
                    }
                }

                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // --- DELETE ---
    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).id.equalsIgnoreCase(id)) {
                deletedStack.push(studentList.remove(i));
                System.out.println("Deleted!");
                return;
            }
        }
        System.out.println("Not found!");
    }

    // --- UNDO ---
    static void undoDelete() {
        if (!deletedStack.isEmpty()) {
            Student s = deletedStack.pop();
            studentList.add(s);
            System.out.println("Recovered: " + s.name);
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    // --- SORT ---
    static void bubbleSort() {
        for (int i = 0; i < studentList.size() - 1; i++) {
            for (int j = 0; j < studentList.size() - i - 1; j++) {
                if (studentList.get(j).marks < studentList.get(j + 1).marks) {
                    Collections.swap(studentList, j, j + 1);
                }
            }
        }
        System.out.println("Sorted by Marks Desc.");
    }

    static void selectionSort() {
        for (int i = 0; i < studentList.size() - 1; i++) {
            int min = i;
            for (int j = i + 1; j < studentList.size(); j++) {
                if (studentList.get(j).id.compareTo(studentList.get(min).id) < 0) {
                    min = j;
                }
            }
            Collections.swap(studentList, i, min);
        }
        System.out.println("Sorted by ID Asc.");
    }

    // --- SEARCH ---
    static void linearSearch() {
        System.out.print("Enter name keyword: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;
        for (Student s : studentList) {
            if (s.name.toLowerCase().contains(key)) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) System.out.println("No result.");
    }

    static void binarySearch() {
        selectionSort();
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        int low = 0, high = studentList.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = id.compareTo(studentList.get(mid).id);

            if (cmp == 0) {
                System.out.println("Found: " + studentList.get(mid));
                return;
            } else if (cmp > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Not found!");
    }

    // --- DISPLAY ---
    static void display() {
        if (studentList.isEmpty()) {
            System.out.println("List is empty.");
        } else {
            studentList.forEach(System.out::println);
        }
    }
}