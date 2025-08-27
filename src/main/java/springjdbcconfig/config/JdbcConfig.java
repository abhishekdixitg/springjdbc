package springjdbcconfig.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import springjdbcconfig.dao.StudentDao;
import springjdbcconfig.dao.StudentDaoImpl;

public class JdbcConfig {

	@Bean("ds")
	public DataSource getDataSource() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/bulk_operation_tool");
		ds.setUsername("root");
		ds.setPassword("aabbhhii");
		return ds;
	}

	@Bean("jdbcTemplate")
	public JdbcTemplate getJdbcTemplate() {
		JdbcTemplate template = new JdbcTemplate();
		template.setDataSource(getDataSource());
		return template;
	}

	@Bean("studentDao")
	public StudentDao getStudentDao() {
		StudentDaoImpl dao = new StudentDaoImpl();
		dao.setJdbcTemplate(getJdbcTemplate());
		return dao;
	}
}
