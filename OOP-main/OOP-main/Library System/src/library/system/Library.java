/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.system;
import static java.lang.System.out;
import java.util.ArrayList;
public class Library {
    private ArrayList <Book> books;
    private ArrayList <Member> members;

    public Library(){
        this.books = new ArrayList <> ();
        this.members = new ArrayList <> ();
    }
    
    public void addBook(Book book){ // use the method name for (naming convention)
       books.add(book);
    }
    
    public void addMember(Member member){ // use the method name for (naming convention)
        members.add(member);
    }
    
    public void borrowBook(Member member, String title){
        Book book = findBook(title);
        if (book != null && book.isAvailable()){
            book.setAvailable(false);
            member.borrowBook(book);
            out.println("Book" + " " + title + ", borrowed by" + " " + member.getName() + ".");
        } else{
            out.println("Book" + " " + title + " is not available or does not exist.");
        }
    }
    
    public void returnBook(Member member, String title){
        Book book = findBook(title);
        if (book != null && !book.isAvailable() && member.getBorrowedBooks().contains(book)){
            book.setAvailable(true);
            member.returnBook(book);
            out.println("Book" + " " + title + ", returned by" + " " + member.getName() + ".");
        } else{
            out.println("Cannot return book" + " " + title + ", it may not be borrowed by" 
                               + " " + member.getName() + ", or does not exist."); 
        }
    }
    
    public Book findBook(String title){
        Outer :for (Book book : books){
            if (book.getTitle().equalsIgnoreCase(title)){
                return book;
            }
        }
        return null;
    }
    
    public ArrayList <Member> listMembersStillHaveBorrowedBooks(){
        ArrayList <Member> membersWithBooks = new ArrayList <> ();
        Outer :for (Member member : members){
            if (!member.getBorrowedBooks().isEmpty()){
                membersWithBooks.add(member);
            }
        }
        return membersWithBooks;
    }
}