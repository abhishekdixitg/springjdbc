package springjdbcconfig.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import springjdbcconfig.model.Student;

public class StudentDaoImpl implements StudentDao {

	JdbcTemplate JdbcTemplate;

	public JdbcTemplate getJdbcTemplate() {
		return JdbcTemplate;
	}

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

	@Autowired
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		JdbcTemplate = jdbcTemplate;
	}

}
