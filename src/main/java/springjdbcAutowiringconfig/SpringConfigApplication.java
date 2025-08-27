package springjdbcAutowiringconfig;

import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import springjdbcAutowiringconfig.config.JdbcConfig;
import springjdbcAutowiringconfig.dao.StudentDao;
import springjdbcAutowiringconfig.model.Student;

public class SpringConfigApplication {
	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);
		JdbcTemplate template = context.getBean("jdbcTemplate", JdbcTemplate.class);
		StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
		/*
		 * Student student = new Student(); student.setId("100006");
		 * student.setName("Ek Aur Ek ek Abhishek");
		 *
		 *
		 * studentDao.insert(student);
		 */
		String query = "select * from student";
		List<Map<String, Object>> students = template.queryForList(query);
		for (Map<String, Object> row : students) {
			System.out.println(row.get("id") + " - " + row.get("name"));
		}

		Student studentData = studentDao.getStudent("100005");

		System.out.println(studentData);
	}
}
