package com.customer.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class CustomerFrontEndController extends AbstractAnnotationConfigDispatcherServletInitializer{

	@Override
	protected Class<?>[] getRootConfigClasses() {
		
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		Class springconfig[]= {CustomerConfig.class};
		return springconfig;
	}
//jspiders/login
	
	/* For this we need to provide implementation as which  url or end point reguest 
	 * should be taken from the server
	 * */
	@Override
	protected String[] getServletMappings() {
		        String[] mapping = {"/jspiders/*"};
		        
		return mapping ;
	}

}
