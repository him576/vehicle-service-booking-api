package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ServiceBooking;
import com.example.demo.repo.VehicalDao;

@Service
public class VehicalServiceImp {

	private VehicalDao vehicledao;

	public VehicalServiceImp(VehicalDao vehicledao) {

		this.vehicledao = vehicledao;
	}

	public ServiceBooking craete(ServiceBooking booking) {
		return vehicledao.save(booking);
	}
	
	public List<ServiceBooking> getAll(){
		return vehicledao.findAll();
	}
	
	public ServiceBooking getById(Long id) {
		return vehicledao.findById(id).orElseThrow(null);
	}
	
	public ServiceBooking update(Long id, ServiceBooking data) {
		ServiceBooking booking = getById(id);
		booking.setCustomerName(data.getCustomerName());
		booking.setVehicleNumber(data.getVehicleNumber());
        booking.setVehicleModel(data.getVehicleModel());
        booking.setServiceType(data.getServiceType());
        booking.setServiceDate(data.getServiceDate());
        
        return vehicledao.save(booking);
	}
	
	public void delete(Long id) {
		vehicledao.delete(getById(id));
	}
	
	public List<ServiceBooking> getByServiceType(String Type){
		return vehicledao.findByServiceType(Type);
	}
	
	public List<ServiceBooking> getAfterDate(LocalDate date){
		return vehicledao.findByServiceDateAfter(date);
	}

}
