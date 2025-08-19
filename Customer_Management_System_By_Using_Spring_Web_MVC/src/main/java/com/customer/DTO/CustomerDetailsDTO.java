package com.customer.DTO;

public class CustomerDetailsDTO
{ 
	private String customername;
	private String customeremailid;
	private String customerpassword;
	private long customermobilenumber;
	private String customergender;
	public CustomerDetailsDTO() {
	}
	public CustomerDetailsDTO(String customername, String customeremailid, String customerpassword,
			long customermobilenumber, String customergender) {
		super();
		this.customername = customername;
		this.customeremailid = customeremailid;
		this.customerpassword = customerpassword;
		this.customermobilenumber = customermobilenumber;
		this.customergender = customergender;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getCustomeremailid() {
		return customeremailid;
	}
	public void setCustomeremailid(String customeremailid) {
		this.customeremailid = customeremailid;
	}
	public String getCustomerpassword() {
		return customerpassword;
	}
	public void setCustomerpassword(String customerpassword) {
		this.customerpassword = customerpassword;
	}
	public long getCustomermobilenumber() {
		return customermobilenumber;
	}
	public void setCustomermobilenumber(long customermobilenumber) {
		this.customermobilenumber = customermobilenumber;
	}
	public String getCustomergender() {
		return customergender;
	}
	public void setCustomergender(String customergender) {
		this.customergender = customergender;
	}
	@Override
	public String toString() {
		return "CustomerDetailsDTO [customername=" + customername + ", customeremailid=" + customeremailid
				+ ", customerpassword=" + customerpassword + ", customermobilenumber=" + customermobilenumber
				+ ", customergender=" + customergender + "]";
	}
	
	

}
