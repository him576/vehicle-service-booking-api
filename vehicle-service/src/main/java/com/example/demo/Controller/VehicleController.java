package com.example.demo.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.VehicalServiceImp;
import com.example.demo.entity.ServiceBooking;

@RestController
@RequestMapping("/api/bookings")
public class VehicleController {

	
	private VehicalServiceImp vsi;

	public VehicleController(VehicalServiceImp vsi) {
		super();
		this.vsi = vsi;
	}
	
	@PostMapping("/vehicles")
	public String addEmp(@RequestBody ServiceBooking s) {
	    vsi.craete(s);
		return "Added Successfully";
		
	}
	
	@GetMapping
	public List<ServiceBooking> getAll() {
        return vsi.getAll();
    }
	
	@GetMapping("{id}")
	public ServiceBooking getById(@PathVariable("id") Long id) {
		return vsi.getById(id);
	}
	
	
	@PutMapping("/{id}")
	public ServiceBooking update(@PathVariable("id") Long id, @RequestBody ServiceBooking booking) {
		return vsi.update(id, booking);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable("id") Long id) {
		vsi.delete(id);
	}
	
	
	@GetMapping("/type/{serviceType}")
	public List<ServiceBooking> getByType(@PathVariable("serviceType") String serviceType){
		return vsi.getByServiceType(serviceType);
	}
	
	
	 @GetMapping("/after")
	    public List<ServiceBooking> getAfter(
	            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
	        return vsi.getAfterDate(date);
	    }
}
