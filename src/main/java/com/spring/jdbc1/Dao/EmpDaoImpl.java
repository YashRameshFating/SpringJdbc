package com.spring.jdbc1.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.spring.jdbc1.entites.Emp;
@Component("EmpDao")
public class EmpDaoImpl implements EmpDao {
	@Autowired
     private JdbcTemplate jdbcTemplate;
	
	@Override
	public int insert(Emp emp) {
		// inserting the values
		String query="insert into employee(id,name,dept) values(?,?,?) ";
		int res=this.jdbcTemplate.update(query,emp.getId(),emp.getName(),emp.getDept());
		return res;
	}
	@Override
	public int delete(int empId) {
		// for delete data
		String query="delete from employee where id=?";
		int r= this.jdbcTemplate.update(query, empId);
		return r;
	}
     
}
