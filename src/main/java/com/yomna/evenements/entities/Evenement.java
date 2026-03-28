package com.yomna.evenements.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evenement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvenement;

    @NotNull
    @Size(min = 4, max = 50)
    private String nomEvenement;

    @NotNull
    @Size(min = 2, max = 100)
    private String lieu;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateEvenement;   // ← aucune contrainte @NotNull ni @PastOrPresent

    @NotNull
    @Size(min = 2, max = 100)
    private String organisateur;

    @ManyToOne
    private Genre genre;

    
}