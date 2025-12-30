package com.versioning.url.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.versioning.url.dto.UsersDto;
import com.versioning.url.dto.UsersDtoV2;
import com.versioning.url.model.Users;
import com.versioning.url.service.URLVersionService;

@RestController
@RequestMapping("/api")
public class URLVersionController {
	@Autowired
	private URLVersionService urlVersionService;
	
	@PostMapping(value = "/users", consumes = "application/json", produces = "application/json")
	public ResponseEntity<Users> createUser(@RequestBody Users user) {
	    
		return new ResponseEntity<>(urlVersionService.saveUser(user),HttpStatus.CREATED);
	}

	
	@GetMapping("/users")
	public ResponseEntity<List<UsersDto>> getAllUsersByV1(){
		List<UsersDto> users =urlVersionService.getAllUsersByV1();
		return ResponseEntity.ok().body(users);
	}
	
	@GetMapping("/v2/users")
	public ResponseEntity<List<UsersDtoV2>> getAllUsersByV2(){
		List<UsersDtoV2> users =urlVersionService.getAllUsersByV2();
		return ResponseEntity.ok().body(users);
	}
	
	@GetMapping(value ="/users",params = "version=3")
	public ResponseEntity<List<UsersDtoV2>> getAllUsersByV2Params(){
		List<UsersDtoV2> users =urlVersionService.getAllUsersByV2();
		return ResponseEntity.ok().body(users);
	}
	
	@GetMapping(value ="/users",headers = "version=4")
	public ResponseEntity<List<UsersDtoV2>> getAllUsersByV2Headers(){
		List<UsersDtoV2> users =urlVersionService.getAllUsersByV2();
		return ResponseEntity.ok().body(users);
	}
	
	@GetMapping(value ="/users",produces = "application/vnd.version-demo-v2+json")
	public ResponseEntity<List<UsersDtoV2>> getAllUsersByV2AcceptPstmanHeader(){
		List<UsersDtoV2> users =urlVersionService.getAllUsersByV2();
		return ResponseEntity.ok().body(users);
	}
}
