package com.example.demo.models;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserExisitRepository;
import com.example.demo.repository.memberRepository;
import com.example.demo.repository.userRepository;

import DTO.userDTO;

@Service
public class UserDAO {
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	userRepository userRepository;
	
	@Autowired
	memberRepository memberRepository;
	
	@Autowired
	UserExisitRepository userrxisitRepository;
	
	
	
	public List<User> findAll() {
	return userRepository.findAll();
	}
	
	public boolean checkid(User user) {
		return userrxisitRepository.existsByUsername(user.getUsername());
	}
	
	
	public void saveUser(userDTO userDto) {
		String encodedPassword = passwordEncoder.encode(userDto.getPassword());
		
		User user = User.builder()
						.username(userDto.getUsername())
						.password(encodedPassword)
						.build();
		
		userRepository.save(user);
	}
	
	public boolean findUs(userDTO dto) {
		
			Optional<User> optionalUser = memberRepository.findByUsername(dto.getUsername());
			User user = optionalUser.orElseThrow(() -> new UsernameNotFoundException("사용자 없음"));
			System.out.println(user);
			return user.getPassword().equals(dto.getPassword());
		
		
	}
	
}
