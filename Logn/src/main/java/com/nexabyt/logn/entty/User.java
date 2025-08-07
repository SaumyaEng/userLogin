package com.nexabyt.logn.entty;


	import jakarta.persistence.*;
import lombok.Data;
	//import jakarta.validation.constraints.*;
	@Data
	@Entity
	@Table(name = "users")
	public class User {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;

	    private String email;

	    private String password;
	    private String confirmPassword;

	   // @Pattern(regexp = "\\d{10}")
	    private String phoneNo;

	    private String address;
	    private String city;
	    private String state;
	    private String pincode;
	    private String businessType;
	    private String aadharCard;
	    private String panCard;

	    @Column(name = "role")
	    private String role; // ADMIN or MERCHANT

	    private boolean active = true; // default active

	    // Getters & Setters
	}

