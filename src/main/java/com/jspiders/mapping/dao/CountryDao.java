package com.jspiders.mapping.dao;

import com.jspiders.mapping.dto.Country;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CountryDao {
	public static void insertcountry(int countryId, String countryname, String population,String president) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		Country country = new Country();
		
		country.setCountryId(countryId);
		country.setCountryname(countryname);
		country.setPopulation(population);
		country.setPresident(president);
		
		transaction.begin();
		manager.persist(country);
		transaction.commit();
		
	}

}
