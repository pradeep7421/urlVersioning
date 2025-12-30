package com.versioning.url.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.versioning.url.dto.UsersDto;
import com.versioning.url.dto.UsersDtoV2;
import com.versioning.url.model.Users;

import jakarta.annotation.PostConstruct;

@Service
public class URLVersionService {

	private final List<Users> users=new ArrayList<>();
	 @PostConstruct
	    public void init() {
	        users.add(new Users(1, "John", "Anderson","john@example.com",9875445l));
	        users.add(new Users(2, "Emma", "perry", "emma@example.com",98755464l));
	        users.add(new Users(1, "JohnSon", "Adam", "johnson@example.com",885455l));
	        users.add(new Users(2, "Eva","katy", "eva@example.com",77785464l));
	    }
	
	public List<UsersDto> getAllUsersByV1() {
		List<UsersDto> dtos = new ArrayList<>();

        for (Users u : users) {
            dtos.add(new UsersDto(u.getId(), u.getFirstName(), u.getEmail(),u.getPhone()));
        }
        return dtos;

	}
	
	public List<UsersDtoV2> getAllUsersByV2() {
		List<UsersDtoV2> dtos = new ArrayList<>();

        for (Users u : users) {
            dtos.add(new UsersDtoV2(u.getId(), u.getFirstName(),u.getLastName(), u.getEmail(),u.getPhone()));
        }
        return dtos;

	}

	public Users saveUser(Users user) {
		users.add(user);
		return user;
	}

}
