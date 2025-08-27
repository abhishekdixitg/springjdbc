package springjdbcAutowiringconfig.dao;

import springjdbcAutowiringconfig.model.Student;

public interface StudentDao {

	public Student getStudent(String studentId);

	public void insert(Student student);
}
