package com.ElevateLabs.Employee.Repository;

import com.ElevateLabs.Employee.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRopository extends JpaRepository<EmployeeEntity,Long> {

}
