public class Question_2 {
    public static void main(String[] args) {
        Library library = new Library();

        try {
            library.borrowBook("Java Programming", 2, 101, "student");
        } catch (BookNotAvailableException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        } catch (InvalidUserException | NullPointerException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }

        try {
            library.borrowBook("Data Structures", 0, 102, "faculty");
        } catch (BookNotAvailableException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        } catch (InvalidUserException | NullPointerException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }

        try {
            library.borrowBook("Algorithms", 1, -5, "student");
        } catch (BookNotAvailableException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        } catch (InvalidUserException | NullPointerException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }

        try {
            library.borrowBook("Operating Systems", 1, 103, "guest");
        } catch (BookNotAvailableException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        } catch (InvalidUserException | NullPointerException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }

        try {
            library.returnBook("Java Programming", 101);
        } catch (InvalidUserException | NullPointerException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }

        try {
            library.returnBook(null, 101);
        } catch (InvalidUserException | NullPointerException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }
    }
}

class Library {
    public void borrowBook(String bookTitle, int availableCopies, int userId, String userRole)
            throws BookNotAvailableException {
        if (bookTitle == null || bookTitle.trim().isEmpty()) {
            throw new NullPointerException("Book title cannot be null or empty.");
        }
        if (availableCopies < 0) {
            throw new IllegalArgumentException("Available copies cannot be negative.");
        }
        if (availableCopies == 0) {
            throw new BookNotAvailableException("No copies available for: " + bookTitle);
        }
        if (userId < 0) {
            throw new InvalidUserException("User ID cannot be negative.");
        }
        if (userRole == null || userRole.trim().isEmpty()) {
            throw new NullPointerException("User role cannot be null or empty.");
        }
        if (!userRole.equals("student") && !userRole.equals("faculty")) {
            throw new InvalidUserException("Invalid user role: " + userRole);
        }
        System.out.println("Book borrowed successfully: " + bookTitle + " by user " + userId + " (" + userRole + ")");
    }

    public void returnBook(String bookTitle, int userId) {
        if (bookTitle == null || bookTitle.trim().isEmpty()) {
            throw new NullPointerException("Book title cannot be null or empty.");
        }
        if (userId < 0) {
            throw new InvalidUserException("User ID cannot be negative.");
        }
        System.out.println("Book returned successfully: " + bookTitle + " by user " + userId);
    }
}

class BookNotAvailableException extends Exception {
    public BookNotAvailableException(String message) {
        super(message);
    }
}

class InvalidUserException extends RuntimeException {
    public InvalidUserException(String message) {
        super(message);
    }
}

// Output:
// Book borrowed successfully: Java Programming by user 101 (student)
// Checked Exception: No copies available for: Data Structures
// Unchecked Exception: User ID cannot be negative.
// Unchecked Exception: Invalid user role: guest
// Book returned successfully: Java Programming by user 101
// Unchecked Exception: Book title cannot be null or empty.
