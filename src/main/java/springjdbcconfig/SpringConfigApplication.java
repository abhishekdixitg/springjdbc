package springjdbcconfig;

import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import springjdbc.dao.StudentDao;
import springjdbc.model.Student;
import springjdbcconfig.config.JdbcConfig;

public class SpringConfigApplication {
	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);
		JdbcTemplate template = context.getBean("jdbcTemplate", JdbcTemplate.class);

		Student student = new Student();
		student.setId("100005");
		student.setName("Ek Aur Ek Abhishek");

		StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
		studentDao.insert(student);

		String query = "select * from student";
		List<Map<String, Object>> students = template.queryForList(query);
		for (Map<String, Object> row : students) {
			System.out.println(row.get("id") + " - " + row.get("name"));
		}
	}
}
