import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Book data: id, name, author, status
    static HashMap<Integer, String> books = new HashMap<>();
    static HashMap<Integer, Boolean> status = new HashMap<>();  // true = available, false = issued

    // Members
    static ArrayList<String> members = new ArrayList<>();

    static String adminUser = "admin";
    static String adminPass = "1234";

    public static void main(String[] args) {
        System.out.println("===== DIGITAL LIBRARY MANAGEMENT SYSTEM =====");

        while (true) {
            System.out.println("\n1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                adminLogin();
            } else if (ch == 2) {
                userMenu();
            } else if (ch == 3) {
                System.out.println("Thank you for using Digital Library");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    // -------------------- ADMIN LOGIN --------------------
    public static void adminLogin() {
        System.out.print("Enter Admin Username: ");
        String u = sc.nextLine();

        System.out.print("Enter Admin Password: ");
        String p = sc.nextLine();

        if (u.equals(adminUser) && p.equals(adminPass)) {
            System.out.println("Login Successful!");
            adminMenu();
        } else {
            System.out.println("Invalid Admin Credentials!");
        }
    }

    // -------------------- ADMIN MENU --------------------
    public static void adminMenu() {
        while (true) {
            System.out.println("\n----- ADMIN MENU -----");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. View All Books");
            System.out.println("4. Add Member");
            System.out.println("5. Delete Member");
            System.out.println("6. Logout");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: addBook(); break;
                case 2: deleteBook(); break;
                case 3: viewBooks(); break;
                case 4: addMember(); break;
                case 5: deleteMember(); break;
                case 6: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // -------------------- ADMIN FUNCTIONS --------------------

    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        books.put(id, name);
        status.put(id, true);

        System.out.println("Book Added Successfully!");
    }

    public static void deleteBook() {
        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();

        if (books.containsKey(id)) {
            books.remove(id);
            status.remove(id);
            System.out.println("Book Deleted Successfully!");
        } else {
            System.out.println("Book ID Not Found!");
        }
    }

    public static void addMember() {
        System.out.print("Enter Member Name: ");
        String member = sc.nextLine();

        members.add(member);
        System.out.println("Member Added Successfully!");
    }

    public static void deleteMember() {
        System.out.print("Enter Member Name to delete: ");
        String member = sc.nextLine();

        if (members.contains(member)) {
            members.remove(member);
            System.out.println("Member Deleted Successfully!");
        } else {
            System.out.println("Member Not Found!");
        }
    }

    public static void viewBooks() {
        System.out.println("\n----- BOOK LIST -----");
        for (int id : books.keySet()) {
            String s = status.get(id) ? "Available" : "Issued";
            System.out.println(id + " - " + books.get(id) + " [" + s + "]");
        }
    }

    // -------------------- USER MENU --------------------
    public static void userMenu() {
        while (true) {
            System.out.println("\n----- USER MENU -----");
            System.out.println("1. View Books");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Logout");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: viewBooks(); break;
                case 2: searchBook(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // -------------------- USER FUNCTIONS --------------------

    public static void searchBook() {
        System.out.print("Enter Book Name to Search: ");
        String bname = sc.nextLine();

        boolean found = false;

        for (int id : books.keySet()) {
            if (books.get(id).equalsIgnoreCase(bname)) {
                System.out.println("Book Found: " + id + " - " + books.get(id));
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book Not Found!");
        }
    }

    public static void issueBook() {
        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();

        if (books.containsKey(id)) {
            if (status.get(id)) {
                status.put(id, false);
                System.out.println("Book Issued Successfully!");
            } else {
                System.out.println("Book Already Issued!");
            }
        } else {
            System.out.println("Invalid Book ID!");
        }
    }

    public static void returnBook() {
        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();

        if (books.containsKey(id)) {
            status.put(id, true);
            System.out.println("Book Returned Successfully!");
        } else {
            System.out.println("Invalid Book ID!");
        }
    }
}