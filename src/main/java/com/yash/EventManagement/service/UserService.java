package com.yash.EventManagement.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yash.EventManagement.entity.Users;
import com.yash.EventManagement.enums.Roles;
import com.yash.EventManagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	@Transactional
	public Users registerUser(String name, String email, String rawPassword, Roles role) {
		if (userRepository.existsByEmail(email)) {
			throw new IllegalArgumentException("An account with this email already exists.");
		}

		Users user = new Users();
		user.setName(name);
		user.setEmail(email.trim().toLowerCase());
		user.setPassword(passwordEncoder.encode(rawPassword));
		user.setRole(role != null ? role : Roles.USER);

		return userRepository.save(user);
	}

	@Transactional(readOnly = true)
	public Users findByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));
	}
}
