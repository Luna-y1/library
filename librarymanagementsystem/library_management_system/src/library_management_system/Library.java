package library_management_system;

public class Library {
	book[] books = new book[50];
	int count = 0;
	
	void addbook(book b) {
		books[count] = b;
		count++;
		System.out.println("Book added successfully!");
	}
	void showBooks() {
		if (count == 0) {
			System.out.println("no books in library");
			return;
		}
		System.out.println("ID | Title | Author | Status");
		for(int i =0; i<count; i++) {
			books[i].displayBook();
		}
	}
	void issueBook(int id) {
		for(int i =0; i<count; i++) {
			if (books[i].bookID == id && !books[i].isIssued) {
			    books[i].isIssued = true;
			    System.out.println("book issued successfully!");
			    return;
			}
	    }
	    System.out.println("book not available or already issued");
    }
	void returnBook(int id) {
		for (int i= 0; i<count; i++) {
			if (books[i].bookID == id && books[i].isIssued) {
				books[i].isIssued = false;
				System.out.println("Book returned successfully!");
				return;
			}
		}
		System.out.println("invalid bookid or book not issued");
	}

}
