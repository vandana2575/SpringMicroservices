package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
		name="Customer",
		description="Schema to hold Customer and Account information"
		)
//the user data converts into Dto so we need to write the validation here i dto object
public class CustomerDto {
	@NotEmpty(message="Name cannot be null or empty")
	@Size(min=5,max=30,message="The lengthod customer should be between 5 and 30")
	@Schema(
			
			description="Name of the Customer",example="Eazy Bytes"
			)
	private String name;
	
	
    @Schema(
			
			description="Email of the Customer",example="vandana@gmail.com"
			)
	@NotEmpty(message="Email cannot be null or empty")
	@Email(message="email address should be valid")
	private String email;
	
    
    
     @Schema(
		
		description="MobileNumber of the Customer",example="6301899355"
		)
	@Pattern(regexp="(^$|[0-9]{10})",message="mobile number must be 10 digits")
	private String mobileNumber;
     
     
     @Schema(
			
			description="Account Details of the Customer"
			)
	private AccountDto accountDto;

}
//we dont have to perform validations on response and error dto becuse we are not getting them as input they are responses from application