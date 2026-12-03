
package com.alpha.theaterservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateTheaterDto {

	@NotNull(message="Name is Required")
    private String name;
	@NotNull(message="Description is Required")
    private String description;
	@NotNull(message="City is Required")
    private String city;

    @Min(value = 6000000000L, message = "Enter a valid 10-digit contact number")
    @Max(value = 9999999999L, message = "Enter a valid 10-digit contact number")
    private Long contactnumber;
    @Email(message = "Enter a valid email")
    private String mailid;

    @Positive(message = "Total screens must be greater than 0")
    private Integer totalscreens;

    public UpdateTheaterDto() {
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

    public Long getContactnumber() {
        return contactnumber;
    }

    public void setContactnumber(Long contactnumber) {
        this.contactnumber = contactnumber;
    }

    public String getMailid() {
        return mailid;
    }

    public void setMailid(String mailid) {
        this.mailid = mailid;
    }

    public Integer getTotalscreens() {
        return totalscreens;
    }

    public void setTotalscreens(Integer totalscreens) {
        this.totalscreens = totalscreens;
    }
}
