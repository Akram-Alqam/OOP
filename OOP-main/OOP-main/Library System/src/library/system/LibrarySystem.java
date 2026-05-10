/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package library.system;
import static java.lang.System.out; // for out the answer or elements without use System (for fun)
import java.util.ArrayList; // l'm sorry late submission
public class LibrarySystem {
    public static void main(String[] args) { 
      Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald");
      Book book2 = new Book("1984", "George Orwell");
      
      Library library = new Library();
      library.addBook(book1); 
      library.addBook(book2); 
      
      Member member1 = new Member("Alice");
      Member member2 = new Member("Bob");
      
      library.addMember(member1);
      library.addMember(member2);
      
      library.borrowBook(member1, "The Great Gatsby");
      library.borrowBook(member2, "1984");
      library.returnBook(member2, "1984");
     
      
      ArrayList <Member> membersWithBorrowedBooks = library.listMembersStillHaveBorrowedBooks();
        out.println("Members with borrowed books: ");
        Outer :for (Member member : membersWithBorrowedBooks){
            out.print(member.getName() + " ");
        }
        out.println();
    }
    
}
