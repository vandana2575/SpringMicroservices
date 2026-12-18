package com.eazybytes.cards.service.impl;


import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;


import com.eazybytes.cards.constants.CardsConstants;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.entities.Cards;
import com.eazybytes.cards.exception.CardAlreadyExistsException;
import com.eazybytes.cards.exception.ResourceNotFoundException;
import com.eazybytes.cards.mapper.CardsMapper;
import com.eazybytes.cards.repositories.CardsRepository;
import com.eazybytes.cards.service.IcardService;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class CardServiceImpl implements IcardService {

	
	
	CardsRepository cardsRepo;
	@Override
	public void createCard(String mobileNumber) {
		// TODO Auto-generated method stub
		
		Optional<Cards> optionalCards=cardsRepo.findByMobileNumber(mobileNumber);
		if(optionalCards.isPresent()) {
			throw new CardAlreadyExistsException("Card already creayed with the registered mobile number"+mobileNumber);
			
		}
		cardsRepo.save(createNewCard(mobileNumber));
		
	}
	private Cards createNewCard(String mobileNumber) {
		Cards newCard=new Cards();
		long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        newCard.setCardNumber(Long.toString(randomCardNumber));
        newCard.setMobileNumber(mobileNumber);
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        return newCard;
	}
	@Override
	public CardsDto fetchCard(String mobileNumber) {
		// TODO Auto-generated method stub
		Cards card=cardsRepo.findByMobileNumber(mobileNumber)
				.orElseThrow(()-> new ResourceNotFoundException("Cards","mobileNumber",mobileNumber));
		CardsDto cardDto=CardsMapper.mapToCardsDto(card, new CardsDto());
		return cardDto;
	}
	@Override
    public boolean updateCardDetails(CardsDto cardsDto) {
        Cards cards = cardsRepo.findByCardNumber(cardsDto.getCardNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Card", "CardNumber", cardsDto.getCardNumber()));
        CardsMapper.mapToCards(cardsDto, cards);
        cardsRepo.save(cards);
        return  true;
    }
	@Override
	public boolean deleteCard(String mobileNumber) {
		// TODO Auto-generated method stub
		Cards card=cardsRepo.findByMobileNumber(mobileNumber)
				.orElseThrow(()->new ResourceNotFoundException("card","MobileNumber",mobileNumber.toString()));
		cardsRepo.delete(card);
		
		return true;
	}
	

}
