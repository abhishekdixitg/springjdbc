package springjdbcAutowiringconfig.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import springjdbcAutowiringconfig.model.Student;

@Component("studentDao")
public class StudentDaoImpl implements StudentDao {

	@Autowired
	JdbcTemplate JdbcTemplate;

	@Override
	public Student getStudent(String studentId) {
		String query = "select * from student where id=?";
		RowMapper<Student> rowMapper = new RowMapperImpl();
		Student student = JdbcTemplate.queryForObject(query, rowMapper, studentId);
		return student;
	}

	@Override
	public void insert(Student student) {

		String query = "INSERT into student(id, name) values (?, ?)";
		JdbcTemplate.update(query, student.getId(), student.getName());

		System.out.println("Record Updated");

	}

}
