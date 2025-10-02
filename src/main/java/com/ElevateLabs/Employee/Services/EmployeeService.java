package com.ElevateLabs.Employee.Services;

import com.ElevateLabs.Employee.Dto.Employee;
import com.ElevateLabs.Employee.Entity.EmployeeEntity;
import com.ElevateLabs.Employee.Entity.EntityForAdd;
import com.ElevateLabs.Employee.Repository.EmployeeRopository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRopository employeeRepository;
    private final ModelMapper modelMapper;

    public List<Employee> getData() {
        List<EmployeeEntity> empEntities = employeeRepository.findAll();
        return empEntities.stream()
                .map(emp -> modelMapper.map(emp, Employee.class))
                .collect(Collectors.toList());
    }

    public Employee postdata(EntityForAdd myentity) {
        EmployeeEntity forentity = modelMapper.map(myentity,EmployeeEntity.class);
        EmployeeEntity entityy = employeeRepository.save(forentity);
        return modelMapper.map(entityy,Employee.class);
    }


    public Long deletebyid(Long myid) {
        employeeRepository.deleteById(myid);
        return myid;
    }

    public Employee FindElementById(Long myid) {
        EmployeeEntity emp = employeeRepository.findById(myid).orElseThrow();
        return modelMapper.map(emp,Employee.class);
    }

    public Employee Updatemethod(Long id, EntityForAdd newEntity) {
        EmployeeEntity emp = employeeRepository.findById(id).orElseThrow();
        modelMapper.map(newEntity,emp);
        employeeRepository.save(emp);
        return modelMapper.map(emp,Employee.class);
    }
}
