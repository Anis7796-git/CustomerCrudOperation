package com.anhee.controller;

import java.io.IOException;
import java.util.Base64;

import org.hibernate.query.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.anhee.dto.CustPageDto;
import com.anhee.dto.Customerdto;
import com.anhee.dto.CustomerdtoWithoutMultipart;
import com.anhee.dto.LoginDto;
import com.anhee.service.ICustromerServiceMgmt;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Customer Crud Operation ", description = "Crud Operation GetUserPageNation, delete,update,Register Customer")
public class CustomerController {

	@Autowired
	private ICustromerServiceMgmt service;

	
	
	
	@Operation(
			summary = "Get Customer with Pagination",
			description = "Fetches Customers From Database with Pagination and Sorting support."
			
			)
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200",
					description = "Customers fetched successfully.",
					content = @Content( schema = @Schema(implementation = Customerdto.class))),
			@ApiResponse(
					responseCode = "400",
					description = "Invalid pagination parameters or internal error occurred while fetching customers."
					)})
	@GetMapping("/getAllCustomer")
	public ResponseEntity<Page> getAllCustomerByPagination(@RequestBody CustPageDto page) {
		
		service.getCustomerBypagination(page);

		return new ResponseEntity<Page>(HttpStatus.OK);
	}
	
	
	
	
	
	
	
	
	
	
	@Operation(summary = "User Login",description = "Verifies user login credentials and returns a response message.")
	
	@ApiResponses(value= {
			@ApiResponse(
					responseCode = "200",
					description = "Login successful. User authenticated."
					),
			@ApiResponse(
					responseCode = "401",
					description = "Invalid credentials. please check username or password." 
					),
			@ApiResponse(
					responseCode = "400",
					description = "Missing or null login fields" 
					)
			
	})
@PostMapping("/loginDetails")
	public ResponseEntity<String> loginCreaditional(@RequestBody LoginDto loginCred) {

		String msg = service.checkCreadtionDetails(loginCred);
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}



	@Operation(
		    summary = "Update Customer Details",
		    description = "Updates customer information based on customer name."
		)
		@ApiResponses(value = {
		    @ApiResponse(
		        responseCode = "200",
		        description = "Customer updated successfully."
		    ),
		    @ApiResponse(
		        responseCode = "404",
		        description = "Customer with given name not found."
		    ),
		    @ApiResponse(
		        responseCode = "400",
		        description = "Invalid input data or update request failed."
		    )
		})

	@PutMapping("/update")
	public ResponseEntity<String> loginCreaditional(@RequestParam String customerName,
			@RequestBody Customerdto customerDto) {

		String msg = service.updateByName(customerName, customerDto);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}

	
	
	@Operation(
		    summary = "Register New Customer",
		    description = "Registers a new customer with the provided details."
		)
		@ApiResponses(value = {
		    @ApiResponse(
		        responseCode = "201",
		        description = "Customer registered successfully."
		    ),
		    @ApiResponse(
		        responseCode = "409",
		        description = "Customer already exists with the provided email or mobile."
		    ),
		    @ApiResponse(
		        responseCode = "400",
		        description = "Invalid registration data or missing fields."
		    )
		})

	@PostMapping("/RegisterCustomer")
	public ResponseEntity<String> postMethodName( @RequestBody CustomerdtoWithoutMultipart customerW3ithoutFile, MultipartFile file) throws IOException {
		
		String encodeToString = Base64.getEncoder().encodeToString(customerW3ithoutFile.getPassword().getBytes());
		customerW3ithoutFile.setPassword(encodeToString);
		
		Customerdto customerdto = new Customerdto();
		BeanUtils.copyProperties(customerW3ithoutFile, customerdto);
		customerdto.setFile(file.getBytes());
		String msg = service.registerCustomer(customerdto);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}

}
