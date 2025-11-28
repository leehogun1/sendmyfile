package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Board;
import com.example.demo.entity.User;
import com.example.demo.models.BoardDAO;
import com.example.demo.models.UserDAO;

import DTO.boardDTO;
import DTO.userDTO;
import jakarta.validation.Valid;

@org.springframework.web.bind.annotation.RestController
public class RestController {
	
	@Autowired
	UserDAO userD;
	
	@Autowired
	BoardDAO boardD;
	
	@GetMapping("/test")
	public  List<User> getMethodName() {
		return userD.findAll();
	}

	@PostMapping("/boardW")
	public Map<String, Object> postMethodName(@RequestBody @Valid boardDTO boardDTO, BindingResult bindingResult) {
		Map<String, Object> response = new HashMap<>();
		
		if (bindingResult.hasErrors()) {
			Map<String, String> errors = bindingResult.getFieldErrors()
					.stream()
					.collect(Collectors.toMap(
							fe -> fe.getField(),
							fe -> fe.getDefaultMessage()
							));
			response.put("status", "error");
			response.put("errors", errors);
			return response;
		}
		try {
			
			boardD.saveBoard(boardDTO);
			response.put("status", "success");
			response.put("message", "작성을 완료하였습니다.");
			
		} catch (Exception e) {
			response.put("status", "fail");
			response.put("message", "작성 실패..." + e.getMessage());
			
		}
		
		return response;
		
	}
	
	
	@PostMapping("/login-Val")
    public Map<String, Object> signup(@RequestBody @Valid userDTO user, BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();
        
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = bindingResult.getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                    fe -> fe.getField(),
                    fe -> fe.getDefaultMessage()
                ));
            response.put("status", "error");
            response.put("errors", errors);
            return response;
        }
        
        boolean validation = userD.findUs(user);
        
        
        response.put("status", "success");
        
        if (validation) {
        	response.put("message", "로그인성공!");
        	
        } else {
        	
        	response.put("message", "비밀번호 또는 아이디가 존재하지 않습니다");
        }
        return response;
    }
	
	@PostMapping("/checkId") 
	public Map<String, Object> checkId(@RequestBody User user) {
		boolean u = userD.checkid(user);
		Map<String, Object> response = new HashMap<>();
		
		if(u) {
			response.put("status", "error");
			response.put("message", "이미존재하는 아이디 입니다!");
			return response;
		}
		
		response.put("status", "success");
		response.put("message", "사용가능한 아이디 입니다.");
		return response;
		
	}
	
	@PostMapping("/signup-Val")
	public Map<String, Object> postMethodName(@RequestBody @Valid userDTO user, BindingResult bindingResult) {
		Map<String, Object> response = new HashMap<>();
		
		if (bindingResult.hasErrors()) {
			Map<String, String> errors = bindingResult.getFieldErrors()
					.stream()
					.collect(Collectors.toMap(
							fe -> fe.getField(), 
							fe -> fe.getDefaultMessage()
							));
			response.put("status", "error");
			response.put("errors", errors);
			return response;
		} 
		
		userD.saveUser(user);
		response.put("status", "success");
		
		return response;

	}
	@GetMapping("/board/findAll")
	public Map<String, Object> findAllboard(@RequestParam(name="page", required = false, defaultValue = "0") int page) {
		Map<String, Object> response = new HashMap<>();
		response.put("result", boardD.selectAll(page));
		return response;
	}
	
	@GetMapping("/board/delete")
	public Map<String, Object> getMethodName(@RequestParam(name="id") Long id) {
		Map<String, Object> response = new HashMap<>();
		
		try {
			boardD.deleteById(id);
			response.put("status", "success");
		} catch (Exception e) {
			boardD.deleteById(id);
			response.put("status", "fail : " + e);

		}
		
		return response;
	}
	
	
	
	@GetMapping("/board/good/{id}")
	public Map<String, Object> boardGood(@RequestBody @PathVariable("id") Long id) {
		Map<String, Object> response = new HashMap<>();
		
		boardD.good(id);
		Board board = boardD.selectById(id)
				.orElseThrow(() -> new IllegalArgumentException("해당글 없음!"));
		
		response.put("good", board.getGood());
		
		return response;
	}
	@GetMapping("/board/bad/{id}")
	public Map<String, Object> boardBad(@PathVariable("id") Long id) {
		Map<String, Object> response = new HashMap<>();
		
		boardD.bad(id);
		Board board = boardD.selectById(id)
				.orElseThrow(() -> new IllegalArgumentException("해당글 없음!"));
		response.put("bad", board.getBad());
		
		return response;
	}
	
	@PostMapping("/boardRevise")
	public Map<String, Object> Revise(@RequestBody @Valid boardDTO boardDTO, BindingResult bindingResult) {
		Map<String, Object> response = new HashMap<>();
		
		if (bindingResult.hasErrors()) {
			Map<String, String> errors = bindingResult.getFieldErrors()
					.stream()
					.collect(Collectors.toMap(
							fe -> fe.getField(),
							fe -> fe.getDefaultMessage()
							));
			response.put("status", "error");
			response.put("errors", errors);
			return response;
		}
		try {
			
			boardD.changeContents(boardDTO);
			response.put("status", "success");
			response.put("message", "수정을 완료하였습니다.");
			
		} catch (Exception e) {
			response.put("status", "fail");
			response.put("message", "수정 실패..." + e.getMessage());
			
		}
		
		return response;
		
	}
	
	
}
