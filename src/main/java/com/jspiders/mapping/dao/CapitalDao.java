package com.jspiders.mapping.dao;

import com.jspiders.mapping.dto.Capital;
import com.jspiders.mapping.dto.Country;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CapitalDao {

	public static void insetCapital(int capitalId, String capitalname, String capitalpopulation, Integer countryId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Capital capital = new Capital();
		capital.setCapitalId(capitalId);
		capital.setCapitalname(capitalname);
		capital.setCapitalpopulation(capitalpopulation);

		if (countryId != null) {
			Country country = manager.find(Country.class, countryId);
			capital.setCountry(country);
		}

		transaction.begin();
		manager.persist(capital);
		transaction.commit();
		System.out.println("insert capital record");

	}
}
