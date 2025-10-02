package com.ElevateLabs.Employee.Controller;


import com.ElevateLabs.Employee.Dto.Employee;
import com.ElevateLabs.Employee.EmployeeDatabaseApplication;
import com.ElevateLabs.Employee.Entity.EntityForAdd;
import com.ElevateLabs.Employee.Services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    private List<Employee> GetData(){
        return employeeService.getData();
    }
    @GetMapping("{myid}")
    private Employee getbuid(@PathVariable Long myid){
        return
        employeeService.FindElementById(myid);
    }

    @PostMapping
    private boolean Postdata(@RequestBody EntityForAdd myentity){
        employeeService.postdata(myentity);
        return true;
    }
    @DeleteMapping("id/{myid}")
    private boolean DeleteByid(@PathVariable Long myid){
        employeeService.deletebyid(myid);
        return true;
    }
    @PutMapping("{id}")
    private Employee UpdateById(@PathVariable Long id,@RequestBody EntityForAdd NewEntity){
        return employeeService.Updatemethod(id,NewEntity);
    }
}
