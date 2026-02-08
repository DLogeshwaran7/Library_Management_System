import java.util.Scanner;

public class LibraryManagement {
    static Scanner sc = new Scanner(System.in);
    static Book[] library = new Book[10];
    static Book[] issueBook = new Book[10];
    static int count=0;
    public static void addBook() {
    	for(int i=0;i<library.length;i++) {
             if(library[i]==null) {
    	         System.out.println("Name of book : ");
    	         String name=sc.next();
    	         System.out.println("Author of book : ");
    	         String author =sc.next();
    	         library[i]=new Book(name,author);
    	         break;
                }
    	 }
    }
    
    public static void issueBook() {
    	System.out.println("Which book you want : ");
    	String bookName=sc.next();
    	for(int i=0;i<library.length;i++) {
    		if(library[i]!=null && library[i].getName().equals(bookName)) {
    			issueBook[count++]=library[i];
    			library[i]=null;
    			System.out.println("Book issued Successfully !");
    			return;
    		}
    	}
    	System.out.println("Book not Found");
    }
    
    public static void returnBook() {
    	System.out.println("Which book you want to return : ");
    	String returnBook=sc.next();
    	for(int i=0;i<issueBook.length;i++) {
    		if(issueBook[i]!=null && issueBook[i].getName().equals(returnBook)) {
    			  for(int j=0;j<library.length;i++) {
    				  if(library[j]==null) {
    					  library[j]=issueBook[i];
    					  System.out.println("Book returned Successfully...");
    					  issueBook[i]=null;
    					  count--;
    					  return;
    				  }
    			  }
    		}
    	}
    	System.out.println("Enter the return book name correctly..");
    }
    
    public static void searchBook() {
    	System.out.println("Enter the book name : ");
    	String name=sc.next();
    	for(int i=0;i<library.length;i++) {
    		if(library[i]!=null && library[i].getName().equals(name)) {
    			System.out.println("The book is available...");
    			library[i].display();
    			return;
    		}
    	}
    	System.out.println("Book is not available...");
    }
    
    public static void displayAllBook() {
    	for(int i=0;i<library.length;i++) {
    		if(library[i] != null) {
    			library[i].display();
    		}
    	}
    }
    
    public static void main(String[] args) {
		int choice=0;
		do {
			System.out.println("=================");
			System.out.println(" 1. Add Book ");
			System.out.println(" 2. Issue Book ");
			System.out.println(" 3. Return Book ");
			System.out.println(" 4. Search Book");
			System.out.println(" 5. Display All Book ");
			System.out.println(" 6. Exit");
			System.out.println("Enter your choice : ");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				addBook();
				break;
			
			case 2:
				 issueBook();
				 break;
				 
			case 3:
				returnBook();
				break;
				
			case 4:
				searchBook();
				break;
				
			case 5:
				displayAllBook();
				break;
				
			case 6:
				System.out.println("Thank you !");
				break;
				
			default:
				System.out.println("Invalid choice");
			
			}
		}while(choice!=6);
	}
}
