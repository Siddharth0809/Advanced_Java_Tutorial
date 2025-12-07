package example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.entity.Depatment;
import example.utils.HibernateUtils;

public class AddDepartmentMain {

	public static void main(String[] args) {
		try (
			SessionFactory factory = HibernateUtils.getSessionFactory();
			Session sessionObj = factory.openSession();
			
			
		)
		{	
			Depatment d1 = new Depatment(11,"IT","Pune",null);
			Depatment d2 = new Depatment(12,"Finance" , "Mumbai" , null);
			
			Transaction tx = sessionObj.beginTransaction();
				sessionObj.persist(d1);
				sessionObj.persist(d2);
				
			tx.commit();
			System.out.println("Departments Added Successfully");
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
