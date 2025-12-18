package in.scalive.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import in.scalive.dto.PostRequestDto;
import in.scalive.dto.PostResponseDto;
import in.scalive.dto.PostUpdateDto;
import in.scalive.entity.Author;
import in.scalive.entity.Category;
import in.scalive.entity.Post;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.AuthorRepository;
import in.scalive.repository.CategoryRepository;
import in.scalive.repository.PostRepository;
import jakarta.transaction.Transactional;

@Service
public class PostService {
	
	private PostRepository postRepository;
	private AuthorRepository authorRepository;
	private CategoryRepository cateRepository;

	public PostService(PostRepository postRepository, AuthorRepository authorRepository,
			CategoryRepository cateRepository) {
		this.postRepository = postRepository;
		this.authorRepository = authorRepository;
		this.cateRepository = cateRepository;
	}

	@Transactional
	public Post createPost(PostRequestDto request) {
		Author author = authorRepository.findById(request.getAuthorId()).orElse(null);
		if (author == null) {
			throw new ResourceNotFoundException("Author not found with id " + request.getAuthorId());
		}

		Category category = cateRepository.findById(request.getCategoryId()).orElse(null);
		if (category == null) {
			throw new ResourceNotFoundException("Category not found with id " + request.getCategoryId());
		}

		Post post = new Post();
		post.setTitle(request.getTitle());
		post.setContent(request.getContent());
		post.setCreatedAt(LocalDateTime.now());
		post.setAuthor(author); // linking post with author
		post.setCategory(category);// linking post with category
		return postRepository.save(post);
	}

	public List<Post> getAllPosts() {
		return postRepository.findAll();
	}

	public Page<PostResponseDto> getAllPosts(int page, int size, String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Post> postsPage  =	postRepository.findAll(pageable);
		List<PostResponseDto> pages=postsPage.stream().map((post)->new PostResponseDto(
                 post.getId(),
                 post.getTitle(),
                 post.getContent(),
                 post.getCategory().getCatName(),
                 post.getAuthor().getName(),
                 post.getCreatedAt()
         )).collect(Collectors.toList());
		 
		Page<PostResponseDto> dtoPage = new PageImpl<>(pages, pageable, postsPage.getTotalElements());
		return dtoPage;
	}

	public Post getPostById(Long id) {
		Post post = postRepository.findById(id).orElse(null);
		if (post == null) {
			throw new ResourceNotFoundException("Post not found with id " + id);
		}
		return post;
	}

	// Search Posts by Term (title/content)
	public List<Post> searchPosts(String term) {
		return postRepository.findByTitleContainingOrContentContaining(term.toLowerCase(), term.toLowerCase());
	}

	public Post updatePost(Long id, PostUpdateDto postUpdateDto) {

		Post existingPost = getPostById(id);
		
		if (postUpdateDto.getTitle() != null)
			existingPost.setTitle(postUpdateDto.getTitle());
		if (postUpdateDto.getContent() != null)
			existingPost.setContent(postUpdateDto.getContent());

		if (postUpdateDto.getCategoryId() != null) {
			Category category = cateRepository.findById(postUpdateDto.getCategoryId()).orElse(null);
			if (category == null) {
				throw new ResourceNotFoundException("Category not found with id " + postUpdateDto.getCategoryId());
			}
			existingPost.setCategory(category);
		}

		if (postUpdateDto.getAuthorId() != null) {
			Author author = authorRepository.findById(postUpdateDto.getAuthorId()).orElse(null);
			if (author == null) {
				throw new ResourceNotFoundException("Author not found with id " + postUpdateDto.getAuthorId());
			}
			existingPost.setAuthor(author);
		}
		return postRepository.save(existingPost);
	}

	public void deletePost(Long id) {
		Post post = getPostById(id);
		postRepository.delete(post);
	}
}
