package model;
import java.time.LocalDateTime; import java.time.format.DateTimeFormatter;
public class Ticket {
 private final int userId,seats; private final String username; private final Movie movie; private final String seatType; private final double base,fee,total; private final LocalDateTime createdAt=LocalDateTime.now();
 public Ticket(int userId,String username,Movie movie,int seats,String seatType){this.userId=userId;this.username=username;this.movie=movie;this.seats=seats;this.seatType=seatType;this.base=movie.getPrice()*seats;this.fee=seatType.equals("VIP")?3.0*seats:0;this.total=base+fee;}
 public double getTotal(){return total;}
 public String toText(){StringBuilder s=new StringBuilder();s.append("=== CINEMA TICKET ===\n");s.append("Date: ").append(createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))).append("\n");s.append("Customer ID: ").append(userId).append("\nCustomer: ").append(username).append("\n\n");s.append("Movie: ").append(movie.getTitle()).append("\nCode: ").append(movie.getCode()).append("\nGenre: ").append(movie.getGenre()).append("\nShow time: ").append(movie.getShowTime()).append("\nDuration: ").append(movie.getDuration()).append(" minutes\nSeats: ").append(seats).append("\nSeat type: ").append(seatType).append("\n\nTicket price: ").append(String.format("%.2f",base)).append("\nVIP extra: ").append(String.format("%.2f",fee)).append("\n-------------------------\nTOTAL: ").append(String.format("%.2f",total)).append("\n========================\nEnjoy your movie!\n");return s.toString();}
}
