package com.customer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.customer.DTO.CustomerDetailsDTO;
//@Controller is the combination of @Component
/* is used to specify the class is used to handle the http request band response
->It is also used to create the bean of user defined controller classes
->It is having class access */
@Controller
public class CustomerController
{
	/*
	   * @RequestMapping is used to create the end point or api or url patter for each
	   *   every http request
	   *   ->It is having class access and method access
	   *   ->It can take string as an argument
	   * Syntax :- @RequestMapping("/urlpattern or api")
	   */

	  /*
	   * @RequestParam is used to get the values from the Query String and map the
	   *   values in variables
	   *   ->It is having method access
	   *   ->It is argument annotation which can take String as an argument
	   * Syntax :- @RequestParam("Name Attribute value")
	   */
	@RequestMapping("/regpage")
	public String registrationPage() {
		System.out.println("Registration Page Method is called");
		return "CustomerRegistration.jsp";

	}
	@RequestMapping("/loginpage")
	public String logInPage() {
		System.out.println("Login Page Method is called");
		return "login.jsp";

	}
	@RequestMapping("/updatepage")
	public String updatePage() {
		return "UpdatePassword.jsp";
		

	}
//	@RequestMapping("/registrationrequest")
//	public void customerRegistrationRequest( @RequestParam("customersname") String customername,
//			@RequestParam("emailid") String customeremailid,
//			@RequestParam("password") String customerpassword,
//			@RequestParam("customermobilenumber")long mobilenumber,
//			@RequestParam("gender")String customergender) 
//	{
//		System.out.println("Request Accepted");
//		System.out.println("Customer Name: "+customername);
//		System.out.println("Customer Emailid: "+customeremailid);
//		System.out.println("Customer Password: "+customerpassword);
//		System.out.println("Customer Mobile Number: "+mobilenumber);
//		System.out.println("Customer Gender: "+customergender);
//		
//000000000000000000000000000000000000000000000000000000000000.0
//	}
	
	@ResponseBody
	@RequestMapping("/registrationrequest")
	public String customerRegistrationRequest(CustomerDetailsDTO customerDetailsDTO) 
	{
		return "<center><h2>Registration Successfull</h2><center>";
		
	}
	@ResponseBody
	@RequestMapping("/updatepasswordrequest")
	public String customerPasswordRequest(String newpassword,String confirmpassword) 
	{
		if(newpassword.equals(confirmpassword))
		{
			return "<center><h2 style='color:green'>Password Updated</h2><center>";
		}
		else {
			return "<center><h2 style='color:red'>Invalid Password</h2><center>";
		}
	}
	@ResponseBody
	@RequestMapping("/loginrequest")
	public String customerloginRequest(String loginemailid,String loginpassword) 
	{
		if((loginpassword.equals("1234"))&& (loginemailid.equals("nikitha@gmail.com")))
		{
			return "<center><h2 style='color:green'>Login Succesfully</h2><center>";
		}
		else {
			return "<center><h2 style='color:red'>Invalid Password or Emailid</h2><center>";
		}
		
	}
}
