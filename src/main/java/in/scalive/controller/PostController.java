package in.scalive.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.PostRequestDto;
import in.scalive.dto.PostResponseDto;
import in.scalive.dto.PostUpdateDto;
import in.scalive.entity.Post;
import in.scalive.service.PostService;
import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/api/posts")
public class PostController {

	    private PostService postService;

	    public PostController(PostService postService) {
	        this.postService = postService;
	    }
	    
	    @PostMapping
	    public ResponseEntity<PostResponseDto> createPost(@RequestBody @Valid PostRequestDto request) {
	    	Post post=postService.createPost(request);
	    	PostResponseDto postResponse=new PostResponseDto(post.getId(),post.getTitle(),post.getContent(),post.getCategory().getCatName(),post.getAuthor().getName(),post.getCreatedAt());
	        return new ResponseEntity<PostResponseDto>(postResponse,HttpStatus.CREATED);
	    }

	    @GetMapping("/getAll")
	    public ResponseEntity<List<PostResponseDto>> getAllPosts(@RequestParam(required = false) String term) {
	    	List<PostResponseDto> postResponse=new ArrayList<>();
	    	List<Post> posts;
	        if (term != null && !term.isBlank()) {
	            posts=postService.searchPosts(term);
	        }
	        posts=postService.getAllPosts();
	        for(Post post:posts) {
	        	PostResponseDto p=new PostResponseDto(post.getId(),post.getTitle(),post.getContent(),post.getCategory().getCatName(),post.getAuthor().getName(),post.getCreatedAt());
	        	postResponse.add(p);
	        }
	        return ResponseEntity.ok(postResponse);
	    }
	    
	    @GetMapping
	    public ResponseEntity<Page<PostResponseDto>> getAllPosts(
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "3") int size,
	            @RequestParam(defaultValue = "createdAt") String sortBy,
	            @RequestParam(defaultValue = "desc") String sortDir) {
	         return ResponseEntity.ok(postService.getAllPosts(page, size, sortBy, sortDir));
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<PostResponseDto> getPostById(@PathVariable Long id) {
	    	Post post=postService.getPostById(id);
	    	PostResponseDto postResponse=new PostResponseDto(post.getId(),post.getTitle(),post.getContent(),post.getCategory().getCatName(),post.getAuthor().getName(),post.getCreatedAt());
	        return ResponseEntity.ok(postResponse);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<PostResponseDto> updatePost(@PathVariable Long id, @RequestBody PostUpdateDto postUpdateDto) {
	    	Post post=postService.updatePost(id,postUpdateDto);
	    	PostResponseDto postResponse=new PostResponseDto(post.getId(),post.getTitle(),post.getContent(),post.getCategory().getCatName(),post.getAuthor().getName(),post.getCreatedAt());
	        return ResponseEntity.ok(postResponse);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deletePost(@PathVariable Long id) {
	    	postService.deletePost(id);
	        return ResponseEntity.ok("Post Deleted Successfully");
	    }
}
