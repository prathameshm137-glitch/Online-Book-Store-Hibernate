package main;

import java.util.ArrayList;
import java.util.List;

import dao.AuthorDAO;
import dao.BookDAO;
import dao.CategoryDAO;
import entity.Author;
import entity.Book;
import entity.Category;

public class MainApp {
    public static void main(String[] args) {
        
//        CategoryDAO categoryDAO = new CategoryDAO();
////
//        // Create a new Category
//        Category newCategory = new Category();
//        newCategory.setName("Fiction");  // or use: new Category("Fiction");
//
//        // Save it using DAO
//        categoryDAO.saveCategory(newCategory);
//
//        System.out.println("Category saved successfully!");
//    	
//    	BookDAO dao2 = new BookDAO();
//    	Book newbooBook=new Book();
//    	newbooBook.setAuthor(newaAuthor);
//    	newbooBook.setCategory(newCategory);
//    	newbooBook.setTitle("Pratik's Dairy");
//    	newbooBook.setPrice(900);
//    	newbooBook.setStock(1000);
//    	dao2.saveBook(newbooBook);
//    	
    	BookDAO dao2 = new BookDAO();
    	Book newbooBook=new Book();
//    	
    	newbooBook.setTitle("Harry Potter");
    	newbooBook.setPrice(900);
    	newbooBook.setStock(1000);
    	dao2.saveBook(newbooBook);
    	System.out.println("book Added succesfuly");
//    	AuthorDAO dao = new AuthorDAO();
//        Author newaAuthor=new Author();
//        newaAuthor.setName("Harry Potter");
//        newaAuthor.setBio("magician");
//        newaAuthor.setBooks(null);
//        List<Book> books = new ArrayList<Book>();
//        books.add(newbooBook);
//        dao.saveAuthor(newaAuthor);
    	
//    	BookDAO bookDAO = new BookDAO();
//
//        // Step 1: Get the existing book by ID (e.g., ID = 1)
//        Book book = bookDAO.getBook(3L);
//
//        if (book != null) {
//            // Step 2: Modify the book's fields
//            book.setTitle("The Alchemist - Updated Edition");
//            book.setPrice(349.0);
//            book.setAuthor(null);
//
//            // Step 3: Update the book
//            bookDAO.updateBook(book);
//
//            System.out.println("Book updated successfully.");
//        } else {
//            System.out.println("Book with ID 1 not found.");
//        }
//        
       
        
        
        
//
//        // 🔍 Search by ID
//        Author a = dao.getAuthorById(1);
//        System.out.println("Found: " + a.getName() + " - " + a.getBio());
//
//        // 🔍 Search by Name
//        dao.getAuthorsByName("Pratik Shinde").forEach(author ->
//            System.out.println(author.getId() + ": " + author.getName())
//        );
//
//        // ✏️ Update
//        a.setBio("Android devloper");
//        dao.updateAuthor(a);
////
////        // ❌ Delete
////        dao.deleteAuthor(3);  // Example ID
   }
}
