package ir.maktabsharif.airplaneticketreservationsystemspringboot.model;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class AirlineCompany implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long airlineId;
    private String username;
    private String password;
    private String email;

    @ToString.Exclude
    @OneToMany(mappedBy = "airlineCompany", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<Flight> flights = new ArrayList<>();
}


