package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.entity.EmpEntity;
import com.service.EmpService;

@RestController
public class EmpController {
	
	@Autowired
	EmpService s;
	
	@PostMapping(value="/postvalues")
	public String postEmp(@RequestBody List<EmpEntity> a)
	{
		return s.postEmp(a);
	}
	
	@GetMapping(value="/getValues")
	public List<EmpEntity> getVal()
	{
		return s.getVal();
	}
	
	@GetMapping(value="/getSingleempdatabyid/{a}")
	public EmpEntity getSingle(@PathVariable int a)
	{
		return s.getSingle(a);
	}
	
	@GetMapping(value="/getSingleEmpDataByName")
	public EmpEntity getSingle()
	{
		return s.getSingle();
	}
	
	
	@PutMapping(value="/updatefullobj/{h}")
	public String getUpdate(@RequestBody EmpEntity e, @PathVariable int h)
	{
		return s.getUpdate(e,h);
	}
	
	@PatchMapping(value="/updatePartiallybyname/{name}")
	public String getUpdate(@RequestBody EmpEntity e, @PathVariable String name)
	{
		return s.getUpdate(e,name);
	}
	

}
