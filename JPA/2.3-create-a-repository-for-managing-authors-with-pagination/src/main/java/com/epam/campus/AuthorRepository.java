package com.epam.campus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Retrieves all authors in a paginated format.
     *
     * @param pageable pagination and sorting information
     * @return page of authors
     */
    Page<Author> findAll(Pageable pageable);

    /**
     * Optional: Find authors by name with pagination
     */
    Page<Author> findByNameContainingIgnoreCase(String name, Pageable pageable);
}