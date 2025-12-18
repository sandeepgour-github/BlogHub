package in.scalive.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.scalive.dto.AuthorRequestDto;
import in.scalive.dto.AuthorUpdateDto;
import in.scalive.entity.Author;
import in.scalive.exception.ResourceAlreadyExistException;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.AuthorRepository;
import in.scalive.repository.PostRepository;

@Service
public class AuthorService {

	private AuthorRepository authorRepository;

	public AuthorService(AuthorRepository authorRepository,PostRepository postRepository) {
		this.authorRepository = authorRepository;
	}

	public Author createUser(AuthorRequestDto request) {
		boolean result = authorRepository.existsByEmail(request.getEmail());
		if (result) {
			throw new ResourceAlreadyExistException("Author already exists with this email");
		}
		Author author=new Author(request.getName(),request.getEmail(),request.getAbout());
		return authorRepository.save(author);
	}

	public List<Author> getAllUsers() {
		return authorRepository.findAll();
	}

	public Author getUserById(Long id) {
		Author author = authorRepository.findById(id).orElse(null);
		if (author == null) {
			throw new ResourceNotFoundException("Author not found with id " + id);
		}
		return author;
	}

	public Author updateUser(Long id, AuthorUpdateDto authorUpdateDto) {
		
		Author existingAuthor = getUserById(id);
		if (authorUpdateDto.getName() != null) existingAuthor.setName(authorUpdateDto.getName());
        if (authorUpdateDto.getEmail() != null) existingAuthor.setEmail(authorUpdateDto.getEmail());
        if (authorUpdateDto.getAbout() != null) existingAuthor.setAbout(authorUpdateDto.getAbout());
        
        return authorRepository.save(existingAuthor);
	}

	public void deleteUser(Long id) {
		Author author=getUserById(id);
		authorRepository.delete(author);
	}
}
