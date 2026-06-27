package com.prathamesh.projectmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits")
    private String phone;

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public CustomerDTO(@NotBlank(message = "Customer name is required") String customerName,
			@Email(message = "Invalid email") @NotBlank(message = "Email is required") String email,
			@Pattern(regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits") String phone) {
		super();
		this.customerName = customerName;
		this.email = email;
		this.phone = phone;
	}

	public CustomerDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
