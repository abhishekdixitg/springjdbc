package springjdbcconfig.dao;

import springjdbcconfig.model.Student;

public interface StudentDao {

	public Student getStudent(String studentId);

	public void insert(Student student);
}
