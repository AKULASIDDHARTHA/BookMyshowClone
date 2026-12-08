package com.alpha.customerservice.service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.alpha.customerservice.dto.ConfirmTicketDto;
import com.alpha.customerservice.dto.CreateCustomerDto;
import com.alpha.customerservice.dto.MovieDto;
import com.alpha.customerservice.dto.ResponseStructure;
import com.alpha.customerservice.dto.SeatDto;
import com.alpha.customerservice.dto.ShowDto;
import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Ticket;
import com.alpha.customerservice.exception.CustomerAlreadyExistWithPhoneException;
import com.alpha.customerservice.exception.CustomerNotFoundException;
import com.alpha.customerservice.exception.SeatNotAvailableException;
import com.alpha.customerservice.exception.SeatNotFoundException;
import com.alpha.customerservice.exception.ShowNotFoundException;
import com.alpha.customerservice.exception.TicketCancellationException;
import com.alpha.customerservice.exception.TicketNotFoundException;
import com.alpha.customerservice.repository.CustomerRepository;
import com.alpha.customerservice.repository.TicketRepository;

import tools.jackson.databind.ObjectMapper;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepo;
    @Autowired
    private TicketRepository ticketRepo;
    
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    
    @Autowired
    private ObjectMapper objectMapper;
    

	@Autowired
	private RestTemplate restTemplate;
	
	@Value("${theater.service.url}")
	private String theaterServiceUrl;

    //create
    public ResponseEntity<ResponseStructure<Customer>> createCustomerAccount(
            CreateCustomerDto createCustomerDto) {

        Optional<Customer> customerOptional =
                customerRepo.findByPhone(createCustomerDto.getPhone());

        System.out.println("Received Phone: " + createCustomerDto.getPhone());

        System.out.println("Is Phone Present: " + customerOptional.isPresent());

        if (customerOptional.isPresent()) {
            throw new CustomerAlreadyExistWithPhoneException();
        }

        Customer newCustomer = new Customer();

        newCustomer.setName(createCustomerDto.getName());
        newCustomer.setMail(createCustomerDto.getMail());
        newCustomer.setPhone(createCustomerDto.getPhone());
        newCustomer.setAge(createCustomerDto.getAge());
        newCustomer.setGender(createCustomerDto.getGender());

        Customer savedCustomer = customerRepo.save(newCustomer);

        ResponseStructure<Customer> responseStructure = new ResponseStructure<Customer>();

        responseStructure.setStatuscode(HttpStatus.CREATED.value());

        responseStructure.setMessage("NEW CUSTOMER CREATED SUCCESSFULLY");

        responseStructure.setData(savedCustomer);

        return new ResponseEntity<ResponseStructure<Customer>>(
                responseStructure, HttpStatus.CREATED);
    }
    
    //FIndCustomer
    public ResponseEntity<ResponseStructure<Customer>> findCustomerById(int id) {

        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("CUSTOMER NOT FOUND"));

        ResponseStructure<Customer> responseStructure = new ResponseStructure<>();

        responseStructure.setStatuscode(HttpStatus.OK.value());
        responseStructure.setMessage("CUSTOMER FOUND SUCCESSFULLY");
        responseStructure.setData(customer);

        return new ResponseEntity<>(responseStructure, HttpStatus.OK);
    }
    
	//delete
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomerById(int id) {
		 Customer customer = customerRepo.findById(id)
	                .orElseThrow(() -> new CustomerNotFoundException("CUSTOMER NOT FOUND"));
		 ResponseStructure<Customer> responseStructure = new ResponseStructure<>();
		 	customerRepo.delete(customer);
	        responseStructure.setStatuscode(HttpStatus.OK.value());
	        responseStructure.setMessage("CUSTOMER DELETED SUCCESSFULLY");
	        responseStructure.setData(null);

	        return new ResponseEntity<>(responseStructure, HttpStatus.OK);
		}
	
	public List<MovieDto> findMovieByName(String moviename) {

		String url = theaterServiceUrl + "/findmovie?moviename=" + moviename;
	    try {
	        ResponseEntity<ResponseStructure<List<MovieDto>>> response =
	                restTemplate.exchange(
	                        url,
	                        HttpMethod.GET,
	                        null,
	                        new ParameterizedTypeReference<ResponseStructure<List<MovieDto>>>() {}
	                );
	        return response.getBody().getData();
	    } catch (org.springframework.web.client.HttpClientErrorException.NotFound ex) {

	        throw new RuntimeException("MOVIES NOT FOUND");
	    }
	}

	public List<SeatDto> selectSeat(long showId) {

		String url = theaterServiceUrl + "/shows/seats/available?showId=" + showId;
		try {

	        ResponseEntity<List<SeatDto>> response =
	                restTemplate.exchange(
	                        url,
	                        HttpMethod.GET,
	                        null,
	                        new ParameterizedTypeReference<List<SeatDto>>() {}
	                );

	        return response.getBody();
	    } catch (HttpClientErrorException.NotFound e) {

	        throw new ShowNotFoundException("SHOW NOT FOUND");
	    }
	}
	

public ConfirmTicketDto bookSeats(long customerId, long showId, List<String> seats) {

    // 1. Find customer
    Customer customer = customerRepo.findById((int) customerId)
            .orElseThrow(() ->
                new CustomerNotFoundException("CUSTOMER NOT FOUND"));

    try {

        // 2. Get show details
    	String showUrl =
    	        theaterServiceUrl + "/theater/findshow?id=" + showId;

        ResponseEntity<ResponseStructure<ShowDto>> showResponse =
                restTemplate.exchange(
                        showUrl,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<ResponseStructure<ShowDto>>() {}
                );

        ShowDto show = showResponse.getBody().getData();

        // 3. Get available seats from Theater Service
        String seatUrl =
                theaterServiceUrl + "/shows/seats/available?showId=" + showId;

        ResponseEntity<List<SeatDto>> seatResponse =
                restTemplate.exchange(
                        seatUrl,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<List<SeatDto>>() {}
                );

        List<SeatDto> availableSeats = seatResponse.getBody();

        // 4. Validate selected seats
        for (String selectedSeat : seats) {

            boolean found = false;

            for (SeatDto seat : availableSeats) {

                if (seat.getSeatno().equalsIgnoreCase(selectedSeat)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                throw new SeatNotAvailableException(
                        selectedSeat + " SEAT DOES NOT EXIST OR IS NOT AVAILABLE");
            }
        }

        // 5. Freeze seats in Redis
        String value = "customer:" + customerId;

        List<String> lockedKeys = new ArrayList<>();

        try {

            for (String seat : seats) {

                String key = getSeatKey(showId, seat);

                Boolean result = redisTemplate.opsForValue()
                        .setIfAbsent(key, value, Duration.ofSeconds(30));

                if (!Boolean.TRUE.equals(result)) {

                    throw new SeatNotAvailableException(
                            seat + " IS ALREADY RESERVED");
                }

                lockedKeys.add(key);
            }

            // 6. Create ConfirmTicketDto
            ConfirmTicketDto dto = new ConfirmTicketDto();

            dto.setMoviename(show.getTitle());
            dto.setDate(show.getDate());
            dto.setTime(show.getTime());
            dto.setLanguage(show.getLanguage());
            dto.setNoOfSeats(seats.size());
            dto.setSeatno(String.join(",", seats));
            dto.setShowId(showId);

            dto.setTicketPrice(show.getPrice());
            dto.setConvenienceFees(0.0);
            dto.setTheatreName("Not Available");
            dto.setScreenNo(show.getScreenno());

            double totalPrice =
                    (show.getPrice() * seats.size()) + dto.getConvenienceFees();

            dto.setTotalPrice(totalPrice);
            dto.setCustomer(customer.getName());
            dto.setCustomerNo(String.valueOf(customer.getPhone()));

            // 7. Store confirmation details in Redis
            String confirmKey = "confirmticket:" + customerId;

            String json = objectMapper.writeValueAsString(dto);

            redisTemplate.opsForValue().set(
                    confirmKey,
                    json,
                    Duration.ofSeconds(30)
            );

            return dto;

        } catch (SeatNotAvailableException e) {

            // Release locks created by this booking attempt
            for (String key : lockedKeys) {

                String existingValue =
                        redisTemplate.opsForValue().get(key);

                if (value.equals(existingValue)) {
                    redisTemplate.delete(key);
                }
            }

            throw e;

        } catch (Exception e) {

            // Release locks if confirmation creation fails
            for (String key : lockedKeys) {

                String existingValue =
                        redisTemplate.opsForValue().get(key);

                if (value.equals(existingValue)) {
                    redisTemplate.delete(key);
                }
            }

            throw new RuntimeException(
                    "TICKET CONFIRMATION FAILED: " + e.getMessage());
        }

    } catch (SeatNotAvailableException e) {
        throw e;
    }
}

	
	
	private String getSeatKey(long showId, String seatNo) {
	    return "lockseat:" + showId + ":" + seatNo.toUpperCase();
	}
	
	public List<SeatDto> availableSeats(long showId) {

		String url =
			    theaterServiceUrl + "/shows/seats/available?showId=" + showId;
	    ResponseEntity<List<SeatDto>> response =
	        restTemplate.exchange(
	            url,
	            HttpMethod.GET,
	            null,
	            new ParameterizedTypeReference<List<SeatDto>>() {}
	        );

	    List<SeatDto> seats = response.getBody();

	    List<SeatDto> availableSeats = new ArrayList<>();

	    for (SeatDto seat : seats) {

	        String key = getSeatKey(showId, seat.getSeatno());

	        // Check whether seat is frozen in Redis
	        String value = redisTemplate.opsForValue().get(key);

	        if (value == null) {
	            availableSeats.add(seat);
	        }
	    }

	    return availableSeats;
	}
	
	
	
	public Ticket confirmTicketAndPay(long custId) {

	    String confirmKey = "confirmticket:" + custId;

	    String json = redisTemplate.opsForValue().get(confirmKey);

	    if (json == null) {
	        throw new RuntimeException("TICKET CONFIRMATION EXPIRED OR NOT FOUND");
	    }

	    try {

	        ConfirmTicketDto dto =
	                objectMapper.readValue(json, ConfirmTicketDto.class);

	        String[] seats = dto.getSeatno().split(",");

	        String lockValue = "customer:" + custId;

	        // 1. Check Redis seat locks
	        for (String seat : seats) {

	            String key = getSeatKey(dto.getShowId(), seat.trim());

	            String value = redisTemplate.opsForValue().get(key);

	            if (!lockValue.equals(value)) {
	                throw new SeatNotAvailableException(
	                        seat + " RESERVATION EXPIRED");
	            }
	        }

	        // 2. Simulated payment
	        boolean payment = true;

	        if (payment) {

	            // 3. Create ticket
	            Ticket ticket = new Ticket(
	                    dto.getCustomer(),
	                    dto.getSeatno(),
	                    dto.getTime(),
	                    dto.getMoviename(),
	                    dto.getScreenNo(),
	                    dto.getTotalPrice(),
	                    dto.getDate(),
	                    dto.getLanguage(),
	                    LocalDateTime.now(),
	                    true,
	                    dto.getShowId(),
	                    custId
	                   
	                    
	            );

	            Ticket savedTicket = ticketRepo.save(ticket);

	            try {

	                // 4. Send selected seats to Theater Service
	                List<String> seatNumbers = new ArrayList<>();

	                for (String seat : seats) {
	                    seatNumbers.add(seat.trim().toUpperCase());
	                }

	                String seatUrl =
	                        theaterServiceUrl + "/shows/seats/lock?showId="
	                                + dto.getShowId();

	                HttpEntity<List<String>> request =
	                        new HttpEntity<>(seatNumbers);

	                restTemplate.exchange(
	                        seatUrl,
	                        HttpMethod.POST,
	                        request,
	                        String.class
	                );

	            } catch (Exception e) {

	                ticketRepo.delete(savedTicket);

	                throw e;
	            }

	            // 5. Delete temporary Redis locks
	            for (String seat : seats) {

	                String key = getSeatKey(dto.getShowId(), seat.trim());

	                String value = redisTemplate.opsForValue().get(key);

	                if (lockValue.equals(value)) {
	                    redisTemplate.delete(key);
	                }
	            }

	            // 6. Delete confirmation details
	            redisTemplate.delete(confirmKey);

	            return savedTicket;
	        }

	        throw new RuntimeException("PAYMENT FAILED");

	    } catch (SeatNotAvailableException e) {

	        throw e;

	    } catch (Exception e) {

	        throw new RuntimeException(
	                "PAYMENT PROCESSING FAILED: " + e.getMessage());
	    }
	}
	    
	public List<SeatDto> cancelSeatSelection(long custId) {

	    String customer = "customer:" + custId;
	    // 1. Get all locked seat keys from Redis
	    Set<String> keys = redisTemplate.keys("lockseat:*");

	    Long showId = null;

	    // 2. Find seats locked by this customer
	    if (keys != null) {

	        for (String key : keys) {
	            String value = redisTemplate.opsForValue().get(key);
	            if (customer.equals(value)) {

	                String[] parts = key.split(":");

	                showId = Long.parseLong(parts[1]);

	                // 3. Remove seat lock
	                redisTemplate.delete(key);
	            }
	        }
	    }
	    redisTemplate.delete("confirmticket:" + custId);
	    if (showId == null) {
	        throw new RuntimeException("NO LOCKED SEATS FOUND");
	    }
	    return availableSeats(showId);
	}

	public List<Ticket> getTicketPurchaseHistory(long custId) {
		
	    List<Ticket> tickets = ticketRepo.findByCustomerId(custId);

	    if (tickets.isEmpty()) {
	        throw new RuntimeException("NO TICKET HISTORY FOUND");
	    }
	    return tickets;
	}

	public Ticket getTicket(Long id) {
	    Optional<Ticket> ticketOptional =
	            ticketRepo.findById(id.intValue());
	    if (ticketOptional.isEmpty()) {
	        throw new RuntimeException("TICKET NOT FOUND");
	    }
	    return ticketOptional.get();
	}

	public ResponseStructure<List<Ticket>> getUpcomingTickets(long customerId) {

	    List<Ticket> tickets = ticketRepo.findByCustomerIdAndDateGreaterThanEqual(
	            customerId, LocalDate.now());

	    if (tickets.isEmpty()) {
	        throw new TicketNotFoundException("NO UPCOMING TICKETS FOUND");
	    }

	    ResponseStructure<List<Ticket>> structure = new ResponseStructure<>();
	    structure.setStatuscode(HttpStatus.OK.value());
	    structure.setMessage("UPCOMING TICKETS FOUND");
	    structure.setData(tickets);

	    return structure;
	}
	
	public ResponseStructure<String> getBookingStatus(int ticketId) {

	    Ticket ticket = ticketRepo.findById(ticketId)
	            .orElseThrow(() -> new TicketNotFoundException("TICKET NOT FOUND"));

	    ResponseStructure<String> structure = new ResponseStructure<>();

	    structure.setStatuscode(HttpStatus.OK.value());

	    if (ticket.isPaymentStatus()) {
	        structure.setMessage("BOOKING CONFIRMED");
	        structure.setData("CONFIRMED");
	    } else {
	        structure.setMessage("PAYMENT NOT COMPLETED");
	        structure.setData("PENDING");
	    }

	    return structure;
	}
	
	public ResponseStructure<Ticket> cancelTicket(int ticketId) {

	    Ticket ticket = ticketRepo.findById(ticketId)
	            .orElseThrow(() -> new TicketNotFoundException("TICKET NOT FOUND"));

	    if (!ticket.isPaymentStatus() ||
	            "CANCELLED".equalsIgnoreCase(ticket.getTicketStatus())) {
	        throw new TicketCancellationException("TICKET CANNOT BE CANCELLED");
	    }

	    ticket.setTicketStatus("CANCELLED");

	    ticketRepo.save(ticket);

	    ResponseStructure<Ticket> structure = new ResponseStructure<>();
	    structure.setStatuscode	(HttpStatus.OK.value());
	    structure.setMessage("TICKET CANCELLED SUCCESSFULLY");
	    structure.setData(ticket);

	    return structure;
	}
	
	public ResponseStructure<Ticket> getCancellationDetails(int ticketId) {

	    Ticket ticket = ticketRepo.findById(ticketId)
	            .orElseThrow(() -> new TicketNotFoundException("TICKET NOT FOUND"));

	    ResponseStructure<Ticket> structure = new ResponseStructure<>();

	    structure.setStatuscode(HttpStatus.OK.value());

	    if ("CONFIRMED".equalsIgnoreCase(ticket.getTicketStatus())) {
	        structure.setMessage("TICKET IS ELIGIBLE FOR CANCELLATION");
	    } else {
	        structure.setMessage("TICKET IS ALREADY CANCELLED");
	    }

	    structure.setData(ticket);

	    return structure;
	}
	public ResponseStructure<String> getRefundStatus(int ticketId) {

	    Ticket ticket = ticketRepo.findById(ticketId)
	            .orElseThrow(() -> new TicketNotFoundException("TICKET NOT FOUND"));

	    if (!"CANCELLED".equalsIgnoreCase(ticket.getTicketStatus())) {
	        throw new TicketCancellationException("TICKET IS NOT CANCELLED");
	    }

	    if (ticket.getRefundStatus() == null) {
	        ticket.setRefundStatus("NOT_INITIATED");
	        ticketRepo.save(ticket);
	    }

	    ResponseStructure<String> structure = new ResponseStructure<>();

	    structure.setMessage("REFUND STATUS FETCHED SUCCESSFULLY");
	    structure.setData(ticket.getRefundStatus());

	    return structure;
	}
}