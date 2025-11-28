package DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class userDTO {
	
	@NotBlank(message = "아이디를 입력하세요")
	@Size(max=16, message = "16자 이상이여용")
	private String username;
	
	@NotBlank(message = "비밀번호는 필수 값!")
	@Size(min=8, max=16, message = "16자 이상이여용")
	private String password;
	
	
}
