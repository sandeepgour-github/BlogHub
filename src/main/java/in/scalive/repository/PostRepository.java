package in.scalive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.scalive.entity.Post;

@Repository
public interface PostRepository extends JpaRepository<Post,Long>{

	List<Post> findByTitleContainingOrContentContaining(String title,String content);
}
