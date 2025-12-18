package in.scalive.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "authors")
public class Author{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Name is required")
	private String name;

	@NotBlank(message="Email is required")
	@Email(message = "Email should be valid")
	private String email;

	@NotBlank(message = "about section is required")
	private String about;

	// One Author -> Many Posts
	@OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
	private java.util.List<Post> posts;

	public Author(String name, String email, String about) {
		this.name = name;
		this.email = email;
		this.about = about;
	}
}
