package com.sprinbootgroomingforredberyl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sprinbootgroomingforredberyl.entity.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

	
	@Autowired
	StudentJpaRepository jpaRepository;
	
	@PostMapping("/add")
	public String create(@RequestBody Student s) {
		return jpaRepository.save(s).toString();
		
	}
	
	@GetMapping("/first3/{dept}")
	public List<Student> getFirst3ByDept(@PathVariable  String dept){
		return jpaRepository.findFirst3ByDeptartment(dept);
	}
	
	@GetMapping("/university/{uni}")
	public List<Student> findAllName(@PathVariable String uni){
		return jpaRepository.findByUniversityOrderByNameAsc(uni);
	}
	//student/all
	@GetMapping("/all")
	public List<Student> findAllStudent(){
		return jpaRepository.allData();
	}
	
	@GetMapping("/name/{name}")
	public List<Student> searchByName(@PathVariable String name){
		return jpaRepository.searchByName(name);
	}
	
	@GetMapping("/getid/{id}")
	public Student findById(@PathVariable int id) {
		Optional<Student> optional = jpaRepository.findById(id);
		if(optional.isPresent()) {
			return optional.get();
		}else {
			throw new IdNotFoundException("id does not exist");
		}
		
	}
	
	@ExceptionHandler(IdNotFoundException.class)
	public String handleIdException(IdNotFoundException exception) {
		return exception.getMessage();
	}
	
	
}
