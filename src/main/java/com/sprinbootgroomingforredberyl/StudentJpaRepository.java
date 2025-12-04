package com.sprinbootgroomingforredberyl;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sprinbootgroomingforredberyl.entity.Student;

public interface StudentJpaRepository extends JpaRepository<Student, Integer>{

	
	public List<Student> findFirst3ByDeptartment(String department);
	
	/**
	 *  public List<Student> findByNameIs(String name);
	 *  public List<Student> findByIdBetween(String start,String end);
	 *  public List<Student> findByMarksGreaterThan(String marks);
	 *  public List<Student> findByMarksLessThan(String marks);
	 * 
	 *    //get , count,read,query
	 *    
	 *    //And,Or,Is,Equals,Between,LessThan,GreaterThan,LessThanEqual,
	 *    GreateThanEqual,After,Before,IsNUll,IsNotNull,NotNull,Like,NotLike,
	 *    StartingWith,EndingWith,Containing,OrderBy,Not,In,NotIn,True,False,IgnoreCase
	 *    
	 *    
	 *    findByDepartmentIsNull();
	 * */
	/**
	 * Select * from student
	 * where university=?
	 * ORDER BY name ASC;
	 * 
	 * Exception
	 * pagination
	 * responsestruvture
	 * */
	
	public List<Student> findByUniversityOrderByNameAsc(String university);
	
	@Query("Select s from Student s where name=?1")
	public List<Student> ByName(String name);
	
	@Query(value="Select * from student",nativeQuery = true)
	public List<Student> allData();
	
	@Query("select s from Student s where s.name=:nam")
	public List<Student> searchByName(@Param("nam") String name);
}
