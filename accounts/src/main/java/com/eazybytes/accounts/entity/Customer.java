package com.eazybytes.accounts.entity;

import com.eazybytes.accounts.dto.AccountDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter@Setter@AllArgsConstructor@NoArgsConstructor
//if table name is diff use @Table(name)
public class Customer extends BaseEntity{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="customer_id")
	private Long CustomerId;
	private String name;
	private String email;
	private String mobileNumber;
	//private AccountDto accountsDto;
	
	
	
	
	

}
