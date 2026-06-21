package maven.Spring_Jdbc;

import org.springframework.context.annotation.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class configJdbc 
{

	@Bean
	public DriverManagerDataSource mydata()
	{
		DriverManagerDataSource data1=new DriverManagerDataSource();
		
		data1.setDriverClassName("com.mysql.cj.jdbc.Driver");
		data1.setUrl("jdbc:mysql://localhost:3306/Address");
		data1.setPassword("rana@01");
		data1.setUsername("root");
		return data1;
	}
	@Bean
	public JdbcTemplate mytemplate()
	{
		JdbcTemplate template =new JdbcTemplate();
		template.setDataSource(mydata());
		
		return template;
		
	}
	
}
