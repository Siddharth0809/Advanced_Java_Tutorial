package example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import example.entity.Exam;
import example.utils.HibernateUtils;

public class RetrieveExamMain {

	public static void main(String[] args) {
		// This class is used to fetch a single exam record based upon its id
		try (
			SessionFactory factory = HibernateUtils.getSessionFactory();
			Session sessionObj = factory.openSession();
		){
			Class<Exam> examClassType = Exam.class;
			Object examCode = "E02";
			Exam foundExam = sessionObj.find(examClassType, examCode);
			if (foundExam != null) {
				System.out.println("Exam with Given Id does Not Exist");
			}
			System.out.println(foundExam);
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}

	}

}
