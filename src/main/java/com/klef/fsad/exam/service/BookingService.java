
	package com.klef.fsad.exam.service;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	import com.klef.fsad.exam.model.Booking;
	import com.klef.fsad.exam.repository.BookingRepository;
	@Service
	public class BookingService 
	{
	    @Autowired
	    private BookingRepository repository;
	    public Booking addBooking(Booking booking) 
	    {
	        if (booking.getBookingId() == null) 
	        {
	            throw new RuntimeException("Booking ID cannot be null");
	        }

	        return repository.save(booking);
	    }

	    public String deleteBooking(Long id) 
	    {
	        if (repository.existsById(id)) 
	        {
	            repository.deleteById(id);
	            return "Booking Deleted Successfully";
	        } 
	        else 
	        {
	            return "Booking Not Found";
	        }
	    }
	}

