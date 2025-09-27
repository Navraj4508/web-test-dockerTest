package com.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.web.Dto.AddressDto;
import com.web.Dto.EmployeeDto;
import com.web.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@RequestMapping("/view")
	public String viewRegisterEmp() {
		return "employee";
	}
	
//	@RequestMapping("/saveReg")
//	public String getEmployeeData(Employee employee, Model model) {
//		employeeService.saveEmployeeDetails(employee);
//		model.addAttribute("msg", "Record is saved");
//		return "employee";
//	}
	
	
	@RequestMapping("/saveReg")
	public String getRegistrationData(@ModelAttribute EmployeeDto employeeDto,AddressDto addressdto ,Model model) {
		employeeService.saveEmployeeDetails(employeeDto, addressdto);
		model.addAttribute("msg", "Record is saved");
        return "employee";
	}

}
