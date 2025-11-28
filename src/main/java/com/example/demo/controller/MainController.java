package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.Board;
import com.example.demo.models.BoardDAO;
import com.example.demo.models.UserDAO;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
public class MainController {

	@Autowired
	UserDAO userD;
	
	@Autowired
	BoardDAO boardD;
	
	@GetMapping("/")
	public String home() {
		return "index";
	}
	@GetMapping("/aboutUs")
	public String goAboutUs() {
		return "aboutUs";
	}
	
	@GetMapping("/signup")
	public String goSignup() {
		return "signup";
	}
	@GetMapping("/board")
	public String goBoard() {
		return "board";
	}
	@GetMapping("/boardW")
	public String goBoardWrite() {
		return "boardWrite";
	}
	
	@GetMapping("/board/Detail/{id}")
	public String goBoardDetail(@PathVariable("id") Long id, Model model) {
		Board board = boardD.selectById(id)
				.orElseThrow(() -> new IllegalArgumentException("해당글 없음!"));
		model.addAttribute("board", board);
		return "boardDetail";
	}
	@GetMapping("/board/revise/{id}")
	public String goBoardRevise(@PathVariable("id") Long id, Model model) {
		Board board = boardD.selectById(id)
				.orElseThrow(() -> new IllegalArgumentException("해당글 없음!"));
		model.addAttribute("title", board.getTitle());
		model.addAttribute("id", board.getId());
		return "boardRevise";
	}
	
	
	
	
}
