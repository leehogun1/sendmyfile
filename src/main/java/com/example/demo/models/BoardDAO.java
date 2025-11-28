package com.example.demo.models;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Board;
import com.example.demo.repository.boardRepository;

import DTO.boardDTO;
import jakarta.transaction.Transactional;

@Service
public class BoardDAO {

	@Autowired
	boardRepository boardRepository;

	@Transactional
	public void saveBoard(boardDTO boardD) {
		Board board = Board.builder().username(boardD.getUsername()).title(boardD.getTitle())
				.contents(boardD.getContents()).build();

		boardRepository.save(board);

	}
	
	@Transactional
	public void changeContents(boardDTO boardD) {
		boardRepository.changeContents(boardD.getId(), boardD.getContents());
	}

	public Page<boardDTO> selectAll(int page) {
		Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());
		Page<Board> boardPage = boardRepository.findAll(pageable);

		return boardPage.map(boardDTO::new);
	}
	
	public Optional<Board> selectById(Long id) {
		return boardRepository.findById(id);
	}
	
	@Transactional
	public void deleteById(Long id) {
		boardRepository.deleteById(id);
	}
	
	@Transactional
	public void good(Long id) {
		boardRepository.increaseGood(id);
	}
	@Transactional
	public void bad(Long id) {
		boardRepository.increasebad(id);
	}
	
	
}
