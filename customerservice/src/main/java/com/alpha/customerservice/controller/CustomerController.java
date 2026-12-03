package com.alpha.customerservice.controller;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.customerservice.dto.BookSeatDto;
import com.alpha.customerservice.dto.ConfirmTicketDto;
import com.alpha.customerservice.dto.CreateCustomerDto;
import com.alpha.customerservice.dto.MovieDto;
import com.alpha.customerservice.dto.ResponseStructure;
import com.alpha.customerservice.dto.SeatDto;
import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Ticket;
import com.alpha.customerservice.service.CustomerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;


@Validated
@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerservice;

    @PostMapping("/customer/createAccount")
    public ResponseEntity<ResponseStructure<Customer>> create(
            @RequestBody  @Valid CreateCustomerDto c) {

        System.out.println("Customer Registered");

        return customerservice.createCustomerAccount(c);
    }
    
    @GetMapping("/customer/findById")
    public ResponseEntity<ResponseStructure<Customer>> findById(@RequestParam int id) {

        return customerservice.findCustomerById(id);
    }
    
    @DeleteMapping("/customer/deleteById")
    public ResponseEntity<ResponseStructure<Customer>> deleteById(
            @RequestParam int id) {

        return customerservice.deleteCustomerById(id);
    }
    
    @GetMapping("/customer/findmovie")
    public List<MovieDto> findMovieByName( @NotBlank(message = "Movie title cannot be empty")@RequestParam String moviename){
    	return customerservice.findMovieByName(moviename);
    }
    
    @GetMapping("/customer/selectseat")
    public ResponseEntity<List<SeatDto>> selectSeat(
        @RequestParam long showId) {
    List<SeatDto> seats = customerservice.selectSeat(showId);
    return ResponseEntity.ok(seats);
}
   
    @GetMapping("/customer/availableSeats")
    public ResponseEntity<List<SeatDto>> availableSeats(
            @RequestParam long showId) {

        List<SeatDto> seats = customerservice.availableSeats(showId);

        return ResponseEntity.ok(seats);
    }
    
    @PostMapping("/customer/bookseat")
    public ResponseEntity<ConfirmTicketDto> bookSeats(
            @Valid @RequestBody BookSeatDto dto) {

        ConfirmTicketDto result = customerservice.bookSeats(
                dto.getCustomerId(),
                dto.getShowId(),
                dto.getSeats()
        );
        return ResponseEntity.ok(result);
    }
    
    @PostMapping("/customer/confirmticket/pay")
    public ResponseEntity<Ticket> confirmTicketAndPay(
            @RequestParam long custid) {

        Ticket ticket = customerservice.confirmTicketAndPay(custid);

        return ResponseEntity.ok(ticket);
    }
    
    
    @DeleteMapping("/customer/cancelSeatSelection")
    public ResponseEntity<List<SeatDto>> cancelSeatSelection(
            @RequestParam long custId) {
        List<SeatDto> result =
                customerservice.cancelSeatSelection(custId);

        return ResponseEntity.ok(result);
    }	
    
    @GetMapping("customer/ticketpurchase/history")
    public ResponseEntity<List<Ticket>> purchaseHistory(@RequestParam Long custId) {
    	 List<Ticket> tickets =
    	            customerservice.getTicketPurchaseHistory(custId);
    	    return ResponseEntity.ok(tickets);
    }
    @GetMapping("/customer/ticketpurchase/find")
    public ResponseEntity<Ticket> getTicket(@RequestParam Long id) {
        Ticket ticket = customerservice.getTicket(id);
        return ResponseEntity.ok(ticket);
    }
    
    @GetMapping("/customer/ticketpurchase/upcoming")
    public ResponseEntity<ResponseStructure<List<Ticket>>> getUpcomingTickets(
            @RequestParam long customerId) {

        ResponseStructure<List<Ticket>> tickets = customerservice.getUpcomingTickets(customerId);

        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/customer/ticketpurchase/status")
    public ResponseEntity<ResponseStructure<String>> getBookingStatus(
            @RequestParam int ticketId) {

        return ResponseEntity.ok(customerservice.getBookingStatus(ticketId));
    }
    
    @DeleteMapping("/customer/ticket/cancel")
    public ResponseEntity<ResponseStructure<Ticket>> cancelTicket(
            @RequestParam int ticketId) {

        return ResponseEntity.ok(customerservice.cancelTicket(ticketId));
    }
    
    @GetMapping("/customer/ticket/cancellation/details")
    public ResponseEntity<ResponseStructure<Ticket>> getCancellationDetails(
            @RequestParam int ticketId) {

        return ResponseEntity.ok(
                customerservice.getCancellationDetails(ticketId));
    }
    
    @GetMapping("/customer/ticket/refund/status")
    public ResponseEntity<ResponseStructure<String>> getRefundStatus(
            @RequestParam int ticketId) {

        return ResponseEntity.ok(customerservice.getRefundStatus(ticketId));
    }
}
