package example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.entity.Exam;
import example.utils.HibernateUtils;

public class CreateExamMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (
			SessionFactory factory = HibernateUtils.getSessionFactory();
			Session sessionObj = factory.openSession();
			
		){
			Exam examObj = new Exam("E06", "MySQL" , "Lab" , 80);
			Transaction tx = sessionObj.beginTransaction();
			sessionObj.persist(examObj);
			tx.commit();
			System.out.println("Exam Created Successfully!!");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
