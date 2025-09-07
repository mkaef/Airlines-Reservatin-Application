package com.synergisticit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.synergisticit.domain.User;
import com.synergisticit.repository.UserRepository;


@Service
public class UserServiceImpl implements UserService {
	@Autowired UserRepository userRepository;
	@Autowired BCryptPasswordEncoder bCrypt;

	@Override
	public User save(User user) {
		String str = bCrypt.encode(user.getPassword());
		user.setPassword(str);
		return userRepository.save(user) ;
	}

	@Override
	public User findById(Long userId) {
	Optional<User> opt =	userRepository.findById(userId);
	if(opt.isPresent()) {
		return opt.get();
	}
		return null ;
	}

	@Override
	public List<User> findAll() {
		
		return userRepository.findAll();
	}

	@Override
	public void deleteById(Long userId) {
		userRepository.deleteById(userId);

	}

	@Override
	public User updateById(Long userId) {
		Optional<User> opt =	userRepository.findById(userId);
		if(opt.isPresent()) {
			return opt.get();
		}	
		
		return null;
	}

	@Override
	public User findByUsername(String username) {
		
		return userRepository.findByUsername(username);
	}

}
