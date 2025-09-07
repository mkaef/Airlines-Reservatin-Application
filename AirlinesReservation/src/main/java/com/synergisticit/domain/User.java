package com.synergisticit.domain;

import java.util.ArrayList;
import java.util.List;



import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@NotNull
	private Long userId;
	@NotEmpty
	private String username;
	@NotEmpty
	private String password;
	@Email
	@NotEmpty
	private String email;
	@NotEmpty
	private String mobileNo;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
	    	name = "user_role",
	    	joinColumns = {@JoinColumn(name="user_id")},
	    	inverseJoinColumns = {@JoinColumn(name="role_id")}
	    
	    		
	    		)
	private List<Role> roles = new ArrayList<>();
}
