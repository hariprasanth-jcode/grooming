package com.sprinbootgroomingforredberyl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sprinbootgroomingforredberyl.entity.User;

@RestController 
/**
 * It is used to handle the request from the client
 *and return the response
 * */
@RequestMapping("/user")
public class UserController {
//http:localhost:8080/login
	//client --> send the data 
	//
	@Autowired
	AppProperties properties;
	
	@Autowired
	UserJpaRepository repository;
	@GetMapping("/login")
	public String login() {
		return "index.html";
	}
	
	@GetMapping("/register/{name}")
	//Read the data from url we will use @pathvariable
	public String register(@PathVariable  String name) {
		return name+"Registered";
	}
	//http:localhost:8080/create?name=Miller
	//create?name=Miller query String
	//@RequestParam
	@PostMapping("/create")
	public String create(@RequestParam String name) {
		return "Hello "+name;
	}
	
	@PostMapping("/user")
	public String user(@RequestBody User user) {
		System.out.println("Data Saved");
		repository.save(user);
		return user.toString();
	}
	
	@GetMapping("/get")
	public String get() {
		//System.out.println(apikey);
		System.out.println(properties.getDescription()); 
		System.out.println(properties.getName());
		System.out.println(properties.getVersion());
		return "";
	}
	//    user/all
	@GetMapping("/all")
	public List<User> getAllUser() {
		return repository.findAll();
	}
	
	@GetMapping("/getid/{id}")
	public User getById(@PathVariable int id) {
		Optional<User> res = repository.findById(id);
		if(res.isPresent()) {
			return res.get();
		}else {
			throw new IdNotFoundException("Id not present");
		}
	}
	
	@DeleteMapping("/delete/{id}")
	public boolean deleteUser(@PathVariable int id) {
		User u=getById(id);
		if(u!=null) {
			repository.delete(u);
			return true;
		}
		return false;
	}
	
	@GetMapping("/getemail/{email}")
	public User findByEmail(@PathVariable String email) {
		 return repository.readByEmail(email);
	}
}
