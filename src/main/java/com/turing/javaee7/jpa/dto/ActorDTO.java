package com.turing.javaee7.jpa.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ActorDTO extends HumanDTO {

	@Override
	public String toString() {
		return "ActorDTO [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", birthday=" + birthday
				+ ", gender=" + gender + "]";
	}

}
