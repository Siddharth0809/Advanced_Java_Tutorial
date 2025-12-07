package example.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import example.entity.Depatment;
import example.entity.Employee;
import example.utils.HibernateUtils;
import org.hibernate.Transaction;

public class LinkEmployeesToDepartmentsMain {

	public static void main(String[] args) {
		// This class loads all the employees , departments and Links them
		try (
			SessionFactory factory = HibernateUtils.getSessionFactory();
			Session sessionObj = factory.openSession();
			)
		{	
			Employee emp1 = sessionObj.find(Employee.class, 101);
			Employee emp2 = sessionObj.find(Employee.class, 101);
			Employee emp3 = sessionObj.find(Employee.class, 101);
			Employee emp4 = sessionObj.find(Employee.class, 101);
			
			//Loading all the departments to which Employee are to be linked
			
			Depatment dept1 = sessionObj.find(Depatment.class, 11);
			Depatment dept2 = sessionObj.find(Depatment.class, 11);
			
			Transaction tx = sessionObj.beginTransaction();
			//Populating list of Employees :emp1,emp2
			List<Employee> empList = List.of(emp1, emp2);

			//Adding these Employees in the form of list to 1st Department
			dept1.setEmployeeList(empList);
			//Adding remaining Employees one by one to 2nd Department
			
			dept1.addEmployee(emp3);
			dept1.addEmployee(emp4);
			tx.commit();
			System.out.println("Employees are Linked To Department Successfully!!");
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
