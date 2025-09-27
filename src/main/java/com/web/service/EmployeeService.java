package com.web.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.Dto.AddressDto;
import com.web.Dto.EmployeeDto;
import com.web.entity.Address;
import com.web.entity.Employee;
import com.web.repository.AddressRepository;
import com.web.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	@Autowired
	private AddressRepository addressRepository;
	
	public void saveEmployeeDetails(EmployeeDto employeedto,AddressDto addressdto) {
		Employee emp = new Employee();
		BeanUtils.copyProperties(employeedto,emp);
		employeeRepository.save(emp);
		
		Address address = new Address();
		BeanUtils.copyProperties(addressdto,address);//-->Copy Data From Dto to Entity
		addressRepository.save(address);
		
	}
	
}
