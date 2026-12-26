package com.example.demo.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ServiceBooking;

public interface VehicalDao extends JpaRepository<ServiceBooking, Long> {

	List<ServiceBooking> findByServiceType(String serviceType);
	
	List<ServiceBooking> findByServiceDateAfter(LocalDate date);
	
}
