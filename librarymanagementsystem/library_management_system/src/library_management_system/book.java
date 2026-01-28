package library_management_system;

public class book {
	int bookID;
	String title;
	String author;
	boolean isIssued;
	
	book(int id, String title, String author){
		this.bookID = id;
		this.title = title;
		this.author = author;
		this.isIssued = false;
	}
	void displayBook() {
		System.out.println(
				bookID + "|" + title +"|" + author +"|" + (isIssued ? "Issued" : "Available")
				);
	}

}
