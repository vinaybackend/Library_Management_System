package com.LibraryInventory.project;

import com.LibraryInventory.project.Dao.BookDao;
import com.LibraryInventory.project.Entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

@SpringBootApplication
public class   LibraryProjectApplication implements CommandLineRunner {
    @Autowired
  private BookDao bookDao;
	public static void main(String[] args) {
		SpringApplication.run(LibraryProjectApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {

		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

			// use for infinite run
			while (true) {

				try {
					System.out.println("PRESS 1 to Add Book");
					System.out.println("PRESS 2 to view the book ");
					System.out.println("PRESS 3 to search the Book");
					System.out.println("PRESS 4 to update the Book");
					System.out.println("PRESS 5 to delete the Book");
					System.out.println("PRESS 6 view the table ");
					System.out.println("PRESS 7 exit application");
					System.out.println("enter your choice");
					int choice = Integer.parseInt(bufferedReader.readLine());

					if (choice == 1) {
						System.out.println("enter the Book title ");
						String title =bufferedReader.readLine();
						System.out.println("enter the author name");
						String author = bufferedReader.readLine();
						System.out.println("enter the language");
						String language = bufferedReader.readLine();
						System.out.println("enter book  available : 0 true/1 false ");
						String available = bufferedReader.readLine();
						boolean isavailable =available.equalsIgnoreCase("T");
						System.out.println("enter about book");
						String about = bufferedReader.readLine();
                     //title,about,author,language,available
						// add the book
						Book book = new Book();
						book.setTitle(title);
						book.setAbout(about);
						book.setAuthor(author);
						book.setLanguage(language);
						book.setAvailable(available);



                       bookDao.save(book);
						System.out.println("book is added successfully");
						System.out.println("------------------------------------");
					} else if (choice == 2) {
						//view the book
						System.out.println("all the book in library");
						System.out.println("-------------------------------");
						System.out.println();
						System.out.println("id | title ");
						List<Book> all = bookDao.getAll();
						all.forEach(book ->
								System.out.println(book.getId() + " | " + book.getTitle()));
					} else if (choice == 3) {
						// search the book
					} else if (choice == 4) {
						// update the book
					} else if (choice == 5) {
						// delete the book
					} else if(choice==6){
						// view the sigle  table
						System.out.println("view book table id ");
						int bookId =Integer.parseInt(bufferedReader.readLine());


					}
					else if (choice == 7) {
						System.out.println("exit the application");
						break;
					} else {
						System.out.println(" invalid choice check ");
					}
				} catch (Exception e){
					System.out.println("error occure : " + e.getMessage() );
				}

			}


		}


	}

