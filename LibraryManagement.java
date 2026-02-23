# Library-Management-System
import java.util.Scanner;

class LibraryBook {
    LibraryBook pre;
    String bookName;
    LibraryBook next;

    public LibraryBook(String bookName) {
        this.bookName = bookName;
        this.pre = null;
        this.next = null;
    }
}

class BorrowSubmit {
    BorrowSubmit pre;
    String studentName;
    String rollNo;
    String bookName;
    int curDate, curMon, curYear;
    int subDate, subMon, subYear;
    int retDate, retMon, retYear;
    BorrowSubmit next;

    public BorrowSubmit(String studentName, String rollNo, String bookName, int curDate, int curMon, int curYear) {
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.bookName = bookName;
        this.curDate = curDate;
        this.curMon = curMon;
        this.curYear = curYear;
        this.pre = null;
        this.next = null;
    }
}

public class LibraryManagement {

    // Method to add a new book to the library
    public static LibraryBook addBook(String bookName, LibraryBook head) {
        LibraryBook newBook = new LibraryBook(bookName);
        if (head == null) {
            return newBook;
        } else {
            LibraryBook temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newBook;
            newBook.pre = temp;
        }
        return head;
    }

    // Method to show all books in the library
    public static void showBooks(LibraryBook head) {
        if (head == null) {
            System.out.println("No books in the library.");
            return;
        }
        LibraryBook temp = head;
        while (temp != null) {
            System.out.println("Book: " + temp.bookName);
            temp = temp.next;
        }
    }

    // Method to borrow a book from the library
    public static BorrowSubmit borrowBook(LibraryBook head, String bookName, String studentName, String rollNo, int curDate, int curMon, int curYear, BorrowSubmit borrowHead) {
        LibraryBook temp = head;
        while (temp != null) {
            if (temp.bookName.equals(bookName)) {
                BorrowSubmit newBorrow = new BorrowSubmit(studentName, rollNo, bookName, curDate, curMon, curYear);
                if (borrowHead == null) {
                    return newBorrow;
                } else {
                    BorrowSubmit tempBorrow = borrowHead;
                    while (tempBorrow.next != null) {
                        tempBorrow = tempBorrow.next;
                    }
                    tempBorrow.next = newBorrow;
                    newBorrow.pre = tempBorrow;
                    return borrowHead;
                }
            }
            temp = temp.next;
        }
        System.out.println("Book not found in the library.");
        return borrowHead;
    }

    // Method to return a borrowed book
    public static BorrowSubmit returnBook(BorrowSubmit borrowHead, String bookName, int retDate, int retMon, int retYear) {
        BorrowSubmit temp = borrowHead;
        while (temp != null) {
            if (temp.bookName.equals(bookName) && temp.retDate == 0) {
                temp.retDate = retDate;
                temp.retMon = retMon;
                temp.retYear = retYear;
                System.out.println("Book returned successfully.");
                return borrowHead;
            }
            temp = temp.next;
        }
        System.out.println("Book not found in borrow records.");
        return borrowHead;
    }

    // Main method to handle user input and operations
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryBook library = null;
        BorrowSubmit borrowSubmit = null;

        while (true) {
            System.out.println("1. Donate Book to Library");
            System.out.println("2. Show All Books in Library");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book name: ");
                    String bookName = scanner.nextLine();
                    library = addBook(bookName, library);
                    break;
                case 2:
                    showBooks(library);
                    break;
                case 3:
                    System.out.print("Enter your name: ");
                    String studentName = scanner.nextLine();
                    System.out.print("Enter your roll number: ");
                    String rollNo = scanner.nextLine();
                    System.out.print("Enter the book name: ");
                    bookName = scanner.nextLine();
                    System.out.print("Enter current date (day, month, year): ");
                    int curDate = scanner.nextInt();
                    int curMon = scanner.nextInt();
                    int curYear = scanner.nextInt();
                    borrowSubmit = borrowBook(library, bookName, studentName, rollNo, curDate, curMon, curYear, borrowSubmit);
                    break;
                case 4:
                    System.out.print("Enter the book name: ");
                    bookName = scanner.nextLine();
                    System.out.print("Enter return date (day, month, year): ");
                    int retDate = scanner.nextInt();
                    int retMon = scanner.nextInt();
                    int retYear = scanner.nextInt();
                    borrowSubmit = returnBook(borrowSubmit, bookName, retDate, retMon, retYear);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
