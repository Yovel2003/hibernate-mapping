package com.jspiders.mapping.dao;

import com.jspiders.mapping.dto.Capital;
import com.jspiders.mapping.dto.Country;
import com.jspiders.mapping.dto.State;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StateDao {
	public static void insertState(int stateId,String s_name,String population,String language,Integer countryId,int capitalId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		State state = new State();
		
		state.setStateId(stateId);
		state.setS_name(s_name);
		state.setPopulation(population);
		state.setLanguage(language);
		

		Country country2 = manager.find(Country.class, countryId);
		state.setCountry(country2);
		
		Capital capital = manager.find(Capital.class, capitalId);
		state.setCapital(capital);
		
		transaction.begin();
		manager.persist(state);
		transaction.commit();

		
	}

}
