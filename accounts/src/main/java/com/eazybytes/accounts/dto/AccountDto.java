package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
@Data
@Schema(
		name="Account",
		description="Schema to hold  Account information"
		)
public class AccountDto {
	
       @Schema(
			
			description="Account Number of EazyBank account"
			)
    @NotEmpty(message="accountNumber cannot be null")
    @Pattern(regexp="(^$|[0-9]{10})",message="Account number must be 10 digits")
	private Long accountNumber;
       
       
       @Schema(
   			
   			description="Account type of EazyBank account",example="savings"
   			)
	
    @NotEmpty(message="account type cannot be empty")
	private String accountType;
       
       
       @Schema(
   			
   			description="Bank address"
   			)
    @NotEmpty(message="branchAddress cannot be empty")
	private String branchAddress;
}
