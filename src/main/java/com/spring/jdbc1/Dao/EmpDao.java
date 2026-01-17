package com.spring.jdbc1.Dao;

import com.spring.jdbc1.entites.Emp;

public interface EmpDao {
      public int insert(Emp emp);  
      public int delete(int empId);
}

