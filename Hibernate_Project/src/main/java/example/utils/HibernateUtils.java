package example.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import example.entity.Depatment;
import example.entity.Employee;
import example.entity.Exam;

public class HibernateUtils {
	
	//This class Handles Programmatic configurations and return SessionFactory
	public static SessionFactory getSessionFactory() throws Exception{
		Configuration cfg = new Configuration();
		//Adding Configuration Specific Properties
		cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
		cfg.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3307/cdac");
		cfg.setProperty("hibernate.connection.username", "root");
		cfg.setProperty("hibernate.connection.password", "root123");
		cfg.setProperty("hibernate.show_sql", "true");
		cfg.setProperty("hibernate.hbm2ddl.auto", "update");
		
		
		//Adding the Entity Class to the Configuration
		cfg.addAnnotatedClass(Exam.class);
		cfg.addAnnotatedClass(Depatment.class);
		cfg.addAnnotatedClass(Employee.class);
		
		SessionFactory factory = cfg.buildSessionFactory();
		return factory;
		
	}
}
