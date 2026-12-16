package com.eazybytes.accounts.controller;
import org.springframework.http.HttpStatus;
/*Instead of autowiring iam using AllArgsConstructor which creates a constructor of all the instance variables and initialize beans */
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IAccountsService;

import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
@RequestMapping(path="/api", produces={MediaType.APPLICATION_JSON_VALUE})

public class AccountsController {
	
	private IAccountsService accountService;
	
	@PostMapping("/create")
	public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomerDto customerDto){
		accountService.createAccount(customerDto);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201));
		
		
	}
	@GetMapping("/fetch")
	public ResponseEntity<CustomerDto> fetchAccountDetail(@RequestParam String mobileNumber){
		CustomerDto customerDto=accountService.fetchAccount(mobileNumber);
		return ResponseEntity.status(HttpStatus.OK).body(customerDto);
		
		
	}
	@PostMapping("/update")
	public ResponseEntity<ResponseDto> updateAccountDetails(@RequestBody CustomerDto customerDto){
		boolean isUpdated=accountService.updateAccount(customerDto);
		if(isUpdated) {
			return  ResponseEntity
					.status(HttpStatus.OK)
					.body(new ResponseDto(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
				
					
					
		}
		else {
			return  ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ResponseDto(AccountsConstants.STATUS_500,AccountsConstants.MESSAGE_500));
				
					
		}
		
	}
	@DeleteMapping("/delete")
	public ResponseEntity<ResponseDto> DeleteAccount(@RequestParam String mobileNumber){
		boolean isDeleted=accountService.deleteAccount(mobileNumber);
		if(isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_DELETE));
        }
		
		
	}
	

}
