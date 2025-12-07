package example.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import example.bean.ExamNameAndDuration;
import example.entity.Exam;
import example.utils.HibernateUtils;

public class ConstructorExpressionMain {

	public static void main(String[] args) {
		// 
		try (
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session sessionObj = factory.openSession();
			){
				String hqlQuery = "SELECT new example.bean.ExamNameAndDuration(ex.name , ex.duration)from Exam ex";
				Query<ExamNameAndDuration> queryRef = sessionObj.createQuery(hqlQuery, ExamNameAndDuration.class);
				List<ExamNameAndDuration> dataObj = queryRef.getResultList();
				
				for(ExamNameAndDuration data : dataObj) {
					String examName = data.getExamName();
					int examDur = data.getExamDuration();
					System.out.println("Name : " + examName + ", Dration : " + examDur);
				}
		
			}
			catch (Exception ex) {
				ex.printStackTrace();
			}

	}

}
