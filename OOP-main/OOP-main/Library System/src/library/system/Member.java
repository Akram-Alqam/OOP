/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.system;
import java.util.ArrayList;
public class Member {
    private String name;
    private ArrayList <Book> borrowedBooks;

    public Member() {
    
    }

    public Member(String name) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }
    
    
    public String getName(){
            return name;
    }
    
    public ArrayList <Book> getBorrowedBooks(){
        return borrowedBooks;
    }
    
    
    public void  borrowBook(Book book){
        borrowedBooks.add(book);
    }
    
    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }
}