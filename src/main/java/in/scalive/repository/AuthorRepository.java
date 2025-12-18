package in.scalive.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.scalive.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author,Long>{
	 boolean existsByEmail(String email);
}
