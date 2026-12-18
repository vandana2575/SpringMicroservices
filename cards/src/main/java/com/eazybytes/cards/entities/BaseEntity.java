package com.eazybytes.cards.entities;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@MappedSuperclass
//this annotation tells it is not entity itself, it doesnot create a separate database table, its fields are mapped into the tables of child entities
//child tables inherits its fields
@Getter @Setter @ToString


@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {
	@CreatedDate
    @Column(updatable = false)
	private LocalDateTime createdAt;
	
	@CreatedBy
    @Column(updatable = false)
	private String createdBy;
	
	@LastModifiedDate
    @Column(insertable = false)
	private LocalDateTime updatedAt;
	
	@LastModifiedBy
    @Column(insertable = false)

	 private String updatedBy;

}
