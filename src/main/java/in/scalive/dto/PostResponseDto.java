package in.scalive.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PostResponseDto {
	private Long id;
    private String title;
    private String content;
    private String categoryName;
    private String authorName;
    private LocalDateTime createdAt;
}

