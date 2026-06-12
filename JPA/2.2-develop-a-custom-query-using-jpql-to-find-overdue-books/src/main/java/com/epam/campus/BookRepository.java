package com.epam.campus;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Finds all books that are overdue based on the provided date.
     *
     * @param today the current date
     * @return list of overdue books
     */
    @Query("SELECT b FROM Book b WHERE b.dueDate < :today")
    List<Book> findOverdueBooks(LocalDate today);

    /**
     * Alternative: Using JPQL CURRENT_DATE function, no parameter needed.
     */
    @Query("SELECT b FROM Book b WHERE b.dueDate < CURRENT_DATE")
    List<Book> findOverdueBooksCurrentDate();
}