package com.anhee.service;

import org.springframework.data.domain.Page;

import com.anhee.dto.CustPageDto;
import com.anhee.dto.Customerdto;
import com.anhee.dto.LoginDto;

public interface ICustromerServiceMgmt {

	String checkCreadtionDetails(LoginDto loginCred);

	String updateByName(String customerName, Customerdto customerDto);

	String registerCustomer(Customerdto customer);

	Page<Customerdto> getCustomerBypagination(CustPageDto page);

}
