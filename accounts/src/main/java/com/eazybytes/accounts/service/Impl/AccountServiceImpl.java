package com.eazybytes.accounts.service.Impl;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountsMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repositories.AccountRepository;
import com.eazybytes.accounts.repositories.CustomerRepository;
import com.eazybytes.accounts.service.IAccountsService;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountsService {
    private CustomerRepository customerRepo;
    private AccountRepository accountsRepo;
    
	@Override
	public void createAccount(CustomerDto customerDto) {
		// TODO Auto-generated method stub
		Customer customer=CustomerMapper.mapToCustomer(customerDto, new Customer());
		Optional<Customer> optionalCustomer=customerRepo.findByMobileNumber(customerDto.getMobileNumber());
		if(optionalCustomer.isPresent()) {
			throw new CustomerAlreadyExistsException("Customer alrady registered with the given mobile number"+customerDto.getMobileNumber());
		}
				
		
		//customer.setCreatedAt(LocalDateTime.now());
		//customer.setCreatedBy("Anonymous");
		Customer SavedCustomer=customerRepo.save(customer);
	    accountsRepo.save(CreateNewAccount(SavedCustomer));
		

	}
	private Accounts CreateNewAccount(Customer customer) {
		Accounts newAccount=new Accounts();
		newAccount.setCustomerId(customer.getCustomerId());
		long randomAccNumber=1000000000L+new Random().nextInt(900000000);
		newAccount.setAccountNumber(randomAccNumber);
		newAccount.setAccountType(AccountsConstants.SAVINGS);
		newAccount.setBranchAddress(AccountsConstants.ADDRESS);
		//newAccount.setCreatedAt(LocalDateTime.now());
		//newAccount.setCreatedBy("Anonymous");
		return newAccount;
		
	}
	@Override
	/*public CustomerDto fetchAccount(String mobileNumber) {
		// TODO Auto-generated method stub
		Customer customer=customerRepo.findByMobileNumber(mobileNumber)
				.orElseThrow(()-> new ResourceNotFoundException("customer","MobileNumber",mobileNumber));
		Accounts account=accountsRepo.findByCustomerId(customer.getCustomerId())
				.orElseThrow(()-> new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString()));
		CustomerDto customerDto=CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
		customerDto.setAccountDto(AccountsMapper.mapToAccountDto(account, new AccountDto()));
		return customerDto;
		
		
		
	}*/
	public CustomerDto fetchAccount(String mobileNumber) {
        Customer customer = customerRepo.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        Accounts accounts = accountsRepo.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString())
        );
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        customerDto.setAccountDto(AccountsMapper.mapToAccountDto(accounts, new AccountDto()));
        return customerDto;
    }
	@Override
	public boolean updateAccount(CustomerDto customerDto) {
		// TODO Auto-generated method stub
		boolean updated=false;
		 Accounts accounts = null;
		AccountDto accountDto=customerDto.getAccountDto();
		if(accountDto!=null) {
			  accounts=accountsRepo.findById(accountDto.getAccountNumber())
		    		 .orElseThrow(()-> new ResourceNotFoundException("Account", "AccountNumber", accountDto.getAccountNumber().toString()));
		}
	  Accounts savedaccounts=AccountsMapper.mapToAccount(accountDto, accounts);
		accountsRepo.save(savedaccounts);
		Long customerId=savedaccounts.getCustomerId();
		Customer customer=customerRepo.findById(customerId)
				.orElseThrow(()-> new ResourceNotFoundException("Customer", "CustomerId", customerId.toString()));
		Customer savedcustomer=CustomerMapper.mapToCustomer(customerDto, customer);
		customerRepo.save(savedcustomer);
		updated=true;
		return updated;
	}
	@Override
	public boolean deleteAccount(String mobileNumber) {
		// TODO Auto-generated method stub
		boolean isDeleted=false;
		Customer customer=customerRepo.findByMobileNumber(mobileNumber)
				.orElseThrow(()->new ResourceNotFoundException("Customer","MobileNumber",mobileNumber));
		Accounts account=accountsRepo.findByCustomerId(customer.getCustomerId())
				.orElseThrow(()->new ResourceNotFoundException("Account","CustomerId",customer.getCustomerId().toString()));
	     customerRepo.delete(customer);
	     accountsRepo.delete(account);
	     isDeleted=true;
	     return isDeleted;
	}
	/* @Override
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }*/

}
