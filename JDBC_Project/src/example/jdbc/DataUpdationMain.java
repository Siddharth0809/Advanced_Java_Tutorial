package example.jdbc;

public class DataUpdationMain {

    public static void main(String[] args) {

        DaoInterface<Student, Integer> daoRef = new StudentDao();

        Student found = daoRef.getOne(104);

        if (found != null) {
            found.setName("Mr. Sameer S. Naik");
            found.setCity("Solhapur");
            daoRef.update(found);   
        } else {
            System.out.println("Student not found.");
        }
    }
}
