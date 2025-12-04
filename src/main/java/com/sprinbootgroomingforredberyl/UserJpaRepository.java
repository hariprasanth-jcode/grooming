package com.sprinbootgroomingforredberyl;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sprinbootgroomingforredberyl.entity.User;

public interface UserJpaRepository extends JpaRepository<User, Integer> {

	public User findByEmail(String email);
	
	public User getByEmail(String email);
	
	public User queryByEmail(String email);
	
	public Long countByEmail(String email);
	
	public User readByEmail(String email);
	
	
	
}
