package ir.maktabsharif.airplaneticketreservationsystemspringboot.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
public class Flight implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long flightId;
    private String flightNumber;
    private Double price;
    private String departureCity;
    private String destinationCity;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    private Integer totalSeats;
    private Integer availableSeats;
    private String aircraftType;

    @Enumerated(EnumType.STRING)
    FlightStatus ticketStatus;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_airline")
    private AirlineCompany airlineCompany;

    @Transient
    public String getFormattedDepartureTime() {
        if (departureTime == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return departureTime.format(formatter);
    }

    @Transient
    public String getFormattedArrivalTime() {
        if (arrivalTime == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return arrivalTime.format(formatter);
    }

    @Transient
    public Long getDurationInMinutes() {
        if (departureTime == null || arrivalTime == null) {
            return 0L;
        }
        return java.time.Duration.between(departureTime, arrivalTime).toMinutes();
    }

    @Transient
    public String getFormattedDuration() {
        long minutes = getDurationInMinutes();
        if (minutes == 0) {
            return "N/A";
        }
        long hours = minutes / 60;
        long remainingMinutes = minutes % 60;

        if (hours > 0 && remainingMinutes > 0) {
            return hours + "h " + remainingMinutes + "m";
        } else if (hours > 0) {
            return hours + "h";
        } else {
            return remainingMinutes + "m";
        }
    }

}
