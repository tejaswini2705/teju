package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.EmpEntity;
import com.repository.EmpRepository;

@Repository
public class EmpDao {
	
	@Autowired
	EmpRepository ds;

	public String postEmp(List<EmpEntity> a) {
		ds.saveAll(a);
		return "Saved";
	}

	public List<EmpEntity> getVal() {
		return ds.findAll();
	}

	public EmpEntity getSingle(int a) {
		// TODO Auto-generated method stub
		return ds.findById(a).get();
	}

	public String getUpdate(EmpEntity e, int h) {
		EmpEntity emp=ds.findById(h).get();
		emp.setSalary(e.getSalary());
		emp.setName(e.getName());
		ds.save(emp);
		return "Savessuccesslly";
	}

	

	public String getUpdate(EmpEntity e, String name) {
		EmpEntity em=getVal().stream().filter(x->x.getName().equals(name)).findFirst().orElse(null);
		em.setSalary(e.getSalary());
		ds.save(em);
		return "saved";
		
	}
	
	

	
	

}
