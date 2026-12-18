package com.eazybytes.cards.repositories;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eazybytes.cards.entities.Cards;

public interface CardsRepository extends JpaRepository<Cards, Long> {
	Optional<Cards> findByMobileNumber(String mobileNumber);
	Optional<Cards> findByCardNumber(String cardNumber);
}
