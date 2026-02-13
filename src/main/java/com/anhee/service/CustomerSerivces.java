package com.anhee.service;

import java.util.Base64;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.anhee.dto.CustPageDto;
import com.anhee.dto.Customerdto;
import com.anhee.dto.LoginDto;
import com.anhee.entity.CustomerEntity;
import com.anhee.repostory.ICustromerRepo;
import com.anhee.userdefineexceptionclasses.LoginNullCreadtion;
import com.anhee.userdefineexceptionclasses.PassNotMatchException;
import com.anhee.userdefineexceptionclasses.RegisterCustomeNullPointerException;
import com.anhee.userdefineexceptionclasses.UpdateByNameCustomerNull;
import com.anhee.userdefineexceptionclasses.UserNameNotFoundException;

@Service
public class CustomerSerivces implements ICustromerServiceMgmt {

	
	private static final  Logger logger=LoggerFactory.getLogger(CustomerSerivces.class);
	@Autowired
	private ICustromerRepo repo;
	
	@Override
	public String checkCreadtionDetails(LoginDto loginCred) {
	logger.info("checkCreadtionDetails method executed with creatinal "+loginCred);
		if(loginCred!=null) {
			
		CustomerEntity entity =	repo.findByEmail(loginCred.getEmail());
			
		if(entity!=null) {
			
			String encodedPassword= new String(Base64.getDecoder().decode(entity.getPassword()));
			
			if(encodedPassword!=null || encodedPassword.equals(loginCred.getPassword())) {
				logger.info("checkCreadtionDetails Sucussecfully and returning the msg"+loginCred);
				return "Welcome Mr."+entity.getFirstName();
			}else {
				throw new  PassNotMatchException("Please Enter your Valid password");
			}
			
		}else {
			throw new UserNameNotFoundException("Please Enter valid Username name Or Register ");
		}
			
		}else throw new LoginNullCreadtion("Please filled the all the details");
	
		
		
	}

	@Override
	public String updateByName(String customerName, Customerdto customerDto) {
		
	 logger.info("UpdateByname method exicuted with CustomerName"+customerName +" and Customer Dto object"+customerDto);
	 
	 
	 	CustomerEntity customerEntity = repo.findByFirstName(customerName);
	 	
	 	if(customerEntity!=null || customerDto!=null) {
	 		
	 		customerEntity.setFirstName(customerDto.getFirstName());
	 		
	 		customerEntity.setLastName(customerDto.getLastName());
	 		
	 		customerEntity.setEmail(customerDto.getEmail());
	 		
	 		customerEntity.setPhoneNumber(customerDto.getPhoneNumber());
	 		customerEntity.setAddress(customerDto.getAddress());
	 		customerEntity.setCity(customerDto.getCity());
	 		
	 		customerEntity.setState(customerDto.getState());
	 		customerEntity.setCountry(customerDto.getCountry());
	 		
	 		customerEntity.setPhoneNumber(customerDto.getPhoneNumber());
	 		customerEntity.setMediaFile(customerDto.getFile());
	 		
	 		String firstName = repo.save(customerEntity).getFirstName();
	 	
	 		 logger.info("UpdateByname method successfully exicuted with out any error ");
	 		
	 		 return "You have Successfully Mr."+firstName;
	 	}else {
	 		
	 		throw new UpdateByNameCustomerNull("Please Enter Valid Customer Name");
	 	}
	 
		
	
	}

	@Override
	public String registerCustomer(Customerdto customer) {
		logger.info("register Method executed successfully with Customer details"+customer);
		CustomerEntity entity = new CustomerEntity();
		BeanUtils.copyProperties(customer, entity);
		if(entity != null) {
		String firstName = repo.save(entity).getFirstName();
		return "Sucessfully Register +"+firstName;
		}
		else {
			throw new RegisterCustomeNullPointerException("Please enter Complete details of Customer");
		}
		
		}
	
	
	

	@Override
	public Page<Customerdto> getCustomerBypagination(CustPageDto page) {
	
	logger.info("Get Customer Details By pagination details is executed successfully");
		
		
		
	 Sort sort=page.getSortingOrder().equalsIgnoreCase("asc")
	? Sort.by(page.getFiledName()).ascending() :
		Sort.by(page.getFiledName()).descending();
	 
	 
	 
	 PageRequest request= PageRequest.of(page.getPageNumber(),page.getPageSize(), sort);
	
	
		Page<CustomerEntity> all = repo.findAll(request);
	
		Page<Customerdto> dtoPage=all.map((entity)->{
			Customerdto dto= new Customerdto();
			BeanUtils.copyProperties(entity, dto);
			return dto;
		});
		
		return dtoPage;
		
	 
		
	}

}
