	package com.alpha.customerservice.entity;
	
	import java.time.LocalDate;
	import java.time.LocalDateTime;
	import java.time.LocalTime;
	
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	
	@Entity
	public class Ticket {
		@Id
		@GeneratedValue(strategy = GenerationType.AUTO)
		private int id;
	    private String username;
	    private String seatno;
	    private LocalTime showtime;          
	    private String moviename;
	    private int screenno;
	    private double totalamount;
	    private LocalDate date;
	    private String language;
	    private LocalDateTime bookingDate;
	    private boolean paymentStatus;
	    private Long showId;
	    
	    private Long customerId;
	    private String ticketStatus = "CONFIRMED";
	    private String refundStatus = "NOT_INITIATED";

	    public String getRefundStatus() {
	        return refundStatus;
	    }

	    public void setRefundStatus(String refundStatus) {
	        this.refundStatus = refundStatus;
	    }
	    
	    
	    
	    public Ticket(String username, String seatno, LocalTime showtime, String moviename, int screenno,
				double totalamount, LocalDate date, String language, LocalDateTime bookingDate,boolean paymentStatus,Long showId,Long customerId) {
			super();
			this.username = username;
			this.seatno = seatno;
			this.showtime = showtime;
			this.moviename = moviename;
			this.screenno = screenno;
			this.totalamount = totalamount;
			this.date = date;
			this.language = language;
			this.bookingDate = bookingDate;
			this.paymentStatus=paymentStatus;
			this.showId=showId;
			this.customerId = customerId;
		}
		public Ticket() {
			super();
		}
		
	    
	    public String getTicketStatus() {
	        return ticketStatus;
	    }

	    public void setTicketStatus(String ticketStatus) {
	        this.ticketStatus = ticketStatus;
	    }
	    
	    public Long getCustomerId() {
	        return customerId;
	    }

	    public void setCustomerId(Long customerId) {
	        this.customerId = customerId;
	    }

	    public Long getShowId() {
	        return showId;
	    }

	    public void setShowId(Long showId) {
	        this.showId = showId;
	    }
	    
		public boolean isPaymentStatus() {
			return paymentStatus;
		}
		public void setPaymentStatus(boolean paymentStatus) {
			this.paymentStatus = paymentStatus;
		}

		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getSeatno() {
			return seatno;
		}
		public void setSeatno(String seatno) {
			this.seatno = seatno;
		}
		public LocalTime getShowtime() {
			return showtime;
		}
		public void setShowtime(LocalTime showtime) {
			this.showtime = showtime;
		}
		public String getMoviename() {
			return moviename;
		}
		public void setMoviename(String moviename) {
			this.moviename = moviename;
		}
		public int getScreenno() {
			return screenno;
		}
		public void setScreenno(int screenno) {
			this.screenno = screenno;
		}
		public double getTotalamount() {
			return totalamount;
		}
		public void setTotalamount(double totalamount) {
			this.totalamount = totalamount;
		}
		public LocalDate getDate() {
			return date;
		}
		public void setDate(LocalDate date) {
			this.date = date;
		}
		public String getLanguage() {
			return language;
		}
		public void setLanguage(String language) {
			this.language = language;
		}
		public LocalDateTime getBookingDate() {
			return bookingDate;
		}
		public void setBookingDate(LocalDateTime bookingDate) {
			this.bookingDate = bookingDate;
		}
	    
	
	}
