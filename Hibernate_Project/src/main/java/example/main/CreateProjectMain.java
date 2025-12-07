package example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import example.entity.Project;

public class CreateProjectMain {

	public static void main(String[] args) {
		// Configure Hibernate
		
		Configuration cfg = new Configuration();
		cfg = cfg.configure();
		//Obtain SessionFactory 
		SessionFactory factory = null;
		Session sessionObj = null;
		try {
			//Obtain SessionFactory 
			factory = cfg.buildSessionFactory();
			
			//Obtain Session
			sessionObj = factory.openSession();
			
			//Instantiate Entity Class(Create an Object Of Entity Class)
			Project myProject =
					new Project(102,"Hotel Booking System " , "Python" , 25);
			
			//Obtain Transaction and start the same
			Transaction tx = sessionObj.beginTransaction();
			 	//Store Data in DataBase
			sessionObj.persist(myProject);//Stores a Records in DB
			
			//Commit the transaction to Save Changes
			tx.commit();
			
			//close the Session 
			sessionObj.close();
			//close the SessionFactory
			factory.close();
			System.out.println("Project Created Successfully!!");
		}
		catch(Exception ex){
			ex.printStackTrace();
		}

	}

}
