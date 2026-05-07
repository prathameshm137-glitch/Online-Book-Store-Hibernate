package main;

// adjust to your actual base package

import dao.AuthorDAO;
import entity.Author;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AuthorDAO authorDAO = new AuthorDAO();

        // Create and save a new author
        Author newAuthor = new Author();
        newAuthor.setName("Pratik Shinde");
        newAuthor.setBio("Java Developer and Author");

        authorDAO.saveAuthor(newAuthor);
        System.out.println("Author saved successfully!");

        // Retrieve and display all authors
        List<Author> authors = authorDAO.getAllAuthors();
        System.out.println("All Authors in DB:");
        for (Author author : authors) {
            System.out.println("ID: " + author.getId() +
                               ", Name: " + author.getName() +
                               ", Bio: " + author.getBio());
        }
    }
}
