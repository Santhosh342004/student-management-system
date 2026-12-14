package com_qsp_util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class PersistenceUtil {
	
	private static final EntityManagerFactory emf = createEntityManagerFactory();

	private static EntityManagerFactory createEntityManagerFactory() {
	    Map<String, Object> properties = new HashMap<>();
	    String databasePassword = System.getenv("DB_PASSWORD");
	    if (databasePassword == null || databasePassword.isBlank()) {
	        throw new IllegalStateException("DB_PASSWORD environment variable must be set.");
	    }
	    properties.put("jakarta.persistence.jdbc.password", databasePassword);
	    return Persistence.createEntityManagerFactory("studentPU", properties);
	}

	public static EntityManager getEntityManager() {
	    return emf.createEntityManager();
	}
}
