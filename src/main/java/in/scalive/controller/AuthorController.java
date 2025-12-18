package in.scalive.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.AuthorRequestDto;
import in.scalive.dto.AuthorResponseDto;
import in.scalive.dto.AuthorUpdateDto;
import in.scalive.entity.Author;
import in.scalive.service.AuthorService;

@RestController
@CrossOrigin
@RequestMapping("/api/users")
public class AuthorController {

    private AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponseDto> createUser(@RequestBody AuthorRequestDto userRequestDto) {
    	Author author=authorService.createUser(userRequestDto);
    	AuthorResponseDto userResponse=new AuthorResponseDto(author.getId(),author.getName(),author.getEmail(),author.getAbout());
        return new ResponseEntity<AuthorResponseDto>(userResponse,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Author>> getAllUsers() {
        return ResponseEntity.ok(authorService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponseDto> getUserById(@PathVariable Long id) {
    	Author author=authorService.getUserById(id);
    	AuthorResponseDto userResponse=new AuthorResponseDto(author.getId(),author.getName(),author.getEmail(),author.getAbout());
        return ResponseEntity.ok(userResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponseDto> updateUser(@PathVariable Long id, @RequestBody AuthorUpdateDto userUpdateDto) {
    	Author updatedUser = authorService.updateUser(id, userUpdateDto);
    	AuthorResponseDto userResponse=new AuthorResponseDto(updatedUser.getId(),updatedUser.getName(),updatedUser.getEmail(),updatedUser.getAbout());
        return ResponseEntity.ok(userResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
    	authorService.deleteUser(id);
        return ResponseEntity.ok("User Deleted Successfully!");
    }
}

