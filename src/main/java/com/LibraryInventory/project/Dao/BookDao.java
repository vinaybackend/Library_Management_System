package com.LibraryInventory.project.Dao;


import com.LibraryInventory.project.Entity.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookDao {

    private JdbcTemplate jdbcTemplate;

    public BookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // save the data
    public Book save(Book book){
        String query ="insert into books (title,about,author,language,available) values(?,?,?,?,?)";

      int rowEffects =  jdbcTemplate.update(query,
              book.getTitle(),
                book.getAbout(),
                book.getAuthor(),
                book.getLanguage(),
                book.getAvailable()
      );
        System.out.println("user add :" + rowEffects);
        return book;
    }
    // delete
    public void delete(int bookid){
        String query = "delete from books where id=?";
      int rowEffects =  jdbcTemplate.update(query,bookid);
        System.out.println("user delete" + rowEffects);
    }
    // update the book
    public void update(int bookid ,Book newBook){
        String query ="update books set title=?,about=?,language=?,available=?, where id =?";
        jdbcTemplate.update(query,

                newBook.getTitle(),
                newBook.getAbout(),
                newBook.getLanguage(),
                newBook.getAvailable(),
                bookid

                );

    }
    // get the book
    public void getBook(int bookid){
        String query = "select * from books where id = ?";
        jdbcTemplate.queryForObject(query,
                new BookRowMapper(),
                bookid
                );
    }

    // get all book
    public List<Book>  getAll(){
        String query ="select * from books";
      List<Book> book =  jdbcTemplate.query(query,
                new BookRowMapper());
      return book;
    }

    // search the book

    public  List<Book> search(String titleKeyword){
        String query= "select * from books where title like ? ";
       List<Book> book =jdbcTemplate.query(query,
                new BookRowMapper(),
                "%" + titleKeyword + "%"
        );
       return book;

    }
}
