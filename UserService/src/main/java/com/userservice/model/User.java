package com.userservice.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="micro_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
	@Id
	@Column(name="id")
	private String userId;
	private String name;
	private String role;
	private String email;
	private String password;
	@Transient
	private List<Rating> rating=new ArrayList<Rating>();

}
