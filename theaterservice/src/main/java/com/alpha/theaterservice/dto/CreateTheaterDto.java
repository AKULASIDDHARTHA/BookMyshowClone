package com.alpha.theaterservice.dto;

import com.alpha.theaterservice.entity.Address;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateTheaterDto {
	@NotBlank(message = "Theater name is required")
    private String name;
	@NotBlank(message = "Description is required")
    private String description;
	@NotBlank(message = "City is required")
    private String city;
	@Min(value = 6000000000L, message = "Enter a valid 10-digit contact number")
	@Max(value = 9999999999L, message = "Enter a valid 10-digit contact number")
    private long contactnumber;
	@NotBlank(message = "Email is required")
	@Email(message = "Enter a valid email,email should contain @gmail.com")
    private String mailid;
	@Positive(message = "Total screens must be greater than 0")
    private int totalscreens;
	@NotNull(message = "Address is required")
    private Address address;
	public CreateTheaterDto() {
		super();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public long getContactnumber() {
		return contactnumber;
	}
	public void setContactnumber(long contactnumber) {
		this.contactnumber = contactnumber;
	}
	public String getMailid() {
		return mailid;
	}
	public void setMailid(String mailid) {
		this.mailid = mailid;
	}
	public int getTotalscreens() {
		return totalscreens;
	}
	public void setTotalscreens(int totalscreens) {
		this.totalscreens = totalscreens;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
    
}
