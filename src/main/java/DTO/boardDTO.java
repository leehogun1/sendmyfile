package DTO;

import com.example.demo.entity.Board;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class boardDTO {
	private Long id;
	
	private String username;
	
	@NotBlank(message = "내용을 입력하세요!")
	private String contents;
	
	@NotBlank(message = "제목을 입력하세요!")
	private String title;
	
	private int good;
	
	private int bad;
	
	public boardDTO(Board board) {
		this.id = board.getId();
		this.username = board.getUsername();
		this.contents = board.getContents();
		this.title = board.getTitle();
		this.good = board.getGood();
		this.bad = board.getBad();
	}
	
}
