package com.spring.jdbc1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages={"com.spring.jdbc1.Dao"})
public class JdbcConfig {
	 @Bean(name= {"ds"})
	 public DriverManagerDataSource getDataSource() {
   	 DriverManagerDataSource ds=new DriverManagerDataSource();
   	 ds.setDriverClassName("com.mysql.jdbc.Driver");
   	 ds.setUrl("jdbc:mysql://localhost:3307/springjdbc1"); 
   	 ds.setUsername("yash");
   	 ds.setPassword("yash123");
    return ds;
	 }
	 @Bean(name= {"jdbcTemplate"})
     public JdbcTemplate getTemplate() {
    	 JdbcTemplate jdbcTemplate=new JdbcTemplate();
    	 jdbcTemplate.setDataSource(getDataSource());
    	 return jdbcTemplate;
     }
}
