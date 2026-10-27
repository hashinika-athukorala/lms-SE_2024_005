package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book(
                "B001", "Clean Code", "Robert C. Martin"
        );

        Book book2 = new Book(
                "B002", "Effective Java", "Joshua Bloch"
        );

        DVD dvd1 = new DVD(
                "D001", "Introduction to Algorithms", 120
        );

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(dvd1);

        Student student1 = new Student("S001", "Kamal");
        Staff staff1 = new Staff("ST001", "Nimal");

        library.addMember(student1);
        library.addMember(staff1);

        library.listItems();
        System.out.println();

        library.listMembers();
        System.out.println();

        library.printAllLateFees(3);
        System.out.println();

        try {
            Book invalidBook = new Book(
                    "B003", "", "Unknown Author"
            );

            library.addItem(invalidBook);

        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Validation error: " + e.getMessage()
            );
        }
    }
}