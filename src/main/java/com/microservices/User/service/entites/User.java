package com.microservices.User.service.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name ="micro_users")
public class User {
	
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
	@Column(name="ID")
	private String userId;
	
	@Column(name="NAME",length=20)
    private String name;
	@Column(name="EMAIL",length=30)
    private String email;
	
	@Column(name="ABOUT" ,length=30)
	private String about;

	
	
	
}
