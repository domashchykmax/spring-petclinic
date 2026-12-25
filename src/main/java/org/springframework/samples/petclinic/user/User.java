package org.springframework.samples.petclinic.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.samples.petclinic.model.BaseEntity;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

	@Column(name = "name", length = 30)
	@NotBlank
	@Size(max = 30)
	private String name;

	@Column(name = "email", length = 50)
	@NotBlank
	@Email
	@Size(max = 50)
	private String email;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}