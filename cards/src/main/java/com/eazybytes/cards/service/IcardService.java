package com.eazybytes.cards.service;

import com.eazybytes.cards.dto.CardsDto;

public interface IcardService {

	public void createCard(String mobileNumber);

	public CardsDto fetchCard(String mobileNumber);

	public boolean updateCardDetails(CardsDto cardsDto);

	public boolean deleteCard(String mobileNumber);
	

}
