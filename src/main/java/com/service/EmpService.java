package com.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.dao.EmpDao;
import com.entity.EmpEntity;
import com.repository.EmpRepository;

@Service
@Repository
public class EmpService {
	
	@Autowired
	EmpDao d;
	@Autowired 
	EmpRepository r;

	public String postEmp(List<EmpEntity> a) {
		return d.postEmp(a);
	}

	public List<EmpEntity> getVal() {
		
		return d.getVal();
	}

	public EmpEntity getSingle(int a) {
		// TODO Auto-generated method stub
		return d.getSingle(a);
	}

	public EmpEntity getSingle() {
		
		return getVal().stream().filter(x->x.getName().equals("Anju")).findFirst().orElse(null);

	}

	public String getUpdate(EmpEntity e, int h) {
	
		return d.getUpdate(e,h);
	}

	public String getUpdate(EmpEntity e, String name) {
		
		return d.getUpdate(e,name);
	}

	

}
