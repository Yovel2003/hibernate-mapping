package com.jspiders.mapping.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Capital {
	@Id
	private int capitalId;
	private String capitalname;
	private String capitalpopulation;
	@OneToOne
	private Country country;
	public int getCapitalId() {
		return capitalId;
	}
	public void setCapitalId(int capitalId) {
		this.capitalId = capitalId;
	}
	public String getCapitalname() {
		return capitalname;
	}
	public void setCapitalname(String capitalname) {
		this.capitalname = capitalname;
	}
	public String getCapitalpopulation() {
		return capitalpopulation;
	}
	public void setCapitalpopulation(String capitalpopulation) {
		this.capitalpopulation = capitalpopulation;
	}
	public Country getCountry() {
		return country;
	}
	public void setCountry(Country country) {
		this.country = country;
	}
	

}
