package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.EmpEntity;

public interface EmpRepository extends JpaRepository<EmpEntity,Integer> {

}
