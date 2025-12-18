package in.scalive.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostRequestDto {
	
	@NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Content is required")
    private String content;
    
    @NotNull(message= "Category is required")
    private Long categoryId; 
    
    @NotNull(message= "Author is required")
    private Long authorId; 
}

