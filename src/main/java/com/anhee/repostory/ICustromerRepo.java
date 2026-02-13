package com.anhee.repostory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anhee.entity.CustomerEntity;

public interface ICustromerRepo extends JpaRepository<CustomerEntity, Integer> {

	CustomerEntity findByEmail(String email);

	

	CustomerEntity findByFirstName(String customerName);

}
