package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Board;

import jakarta.transaction.Transactional;

public interface boardRepository extends JpaRepository<Board, Long> {

	// 유저로 검색
	Page<Board> findByUsername(String keyword, Pageable pageable);

	// 내용으로 검색
	Page<Board> findByContentsContaining(String keyword, Pageable pageable);

	@Modifying
	@Transactional
	@Query("update Board set good = good + 1 where id = :id")
	int increaseGood(@Param("id") Long id);

	@Modifying
	@Transactional
	@Query("update Board set bad = bad - 1 where id = :id")
	int increasebad(@Param("id") Long id);

	@Modifying
	@Transactional
	@Query("update Board set contents = :contents where id = :id")
	int changeContents(@Param("id") Long id, @Param("contents") String contents);

}
