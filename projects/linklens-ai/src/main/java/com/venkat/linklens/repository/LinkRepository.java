package com.venkat.linklens.repository;

import com.venkat.linklens.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * THE STOREKEEPER (@Repository / JpaRepository):
 * Spring Data JPA automatically implements save(), findById(), delete(),
 * and generates SQL for custom derived methods like findByShortCode()!
 */
public interface LinkRepository extends JpaRepository<Link, Long> {

    // Generates: SELECT * FROM links WHERE short_code = ?
    Optional<Link> findByShortCode(String shortCode);

    // Generates: SELECT COUNT(*) > 0 FROM links WHERE short_code = ?
    boolean existsByShortCode(String shortCode);
}
