package example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.entity.Exam;
import example.utils.HibernateUtils;

public class UpdateExamMain {

	public static void main(String[] args) {
		// This class is used to fetch a single exam record based upon its id and perform some delete operation on that
		try (
			SessionFactory factory = HibernateUtils.getSessionFactory();
			Session sessionObj = factory.openSession();
		){
			//Class<Exam> examClassType = Exam.class;
			//Object examCode = "E02";
			Exam foundExam = sessionObj.find(Exam.class, "E03");
			if (foundExam != null) {
				Transaction tx = sessionObj.beginTransaction();
					foundExam.setName("Jakarta EE");
					foundExam.setType("Lab");
				tx.commit();
				System.out.println("Exam record Updated Succefully");
			}
			System.out.println(foundExam);
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}

	}

}
