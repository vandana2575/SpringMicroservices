package com.eazybytes.accounts.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
@Data
public class AccountDto {
    @NotEmpty(message="accountNumber cannot be null")
    @Pattern(regexp="(^$|[0-9]{10})",message="Account number must be 10 digits")
	private Long accountNumber;
	
    @NotEmpty(message="account type cannot be empty")
	private String accountType;

    @NotEmpty(message="branchAddress cannot be empty")
	private String branchAddress;
}
