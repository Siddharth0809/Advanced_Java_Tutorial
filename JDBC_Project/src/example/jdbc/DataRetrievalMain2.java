package example.jdbc;

import java.util.Collection;

public class DataRetrievalMain2 {

    public static void main(String[] args) {

        DaoInterface<Student, Integer> daoRef = new StudentDao();

        Collection<Student> allStudents = daoRef.getAll();

        allStudents.forEach(st -> System.out.println(st));

        System.out.println("==================================");

        Student std = daoRef.getOne(103);

        if (std != null) {
            System.out.println(std);
        } else {
            System.out.println("Student with this id does not exist.");
        }
    }
}


