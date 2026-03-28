package com.yomna.evenements.dto;

import com.yomna.evenements.entities.Genre;
import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvenementDTO {
    private Long idEvenement;
    private String nomEvenement;
    private String lieu;
    private Date dateEvenement;
    private String organisateur;
    private Genre genre;
    private String nomGenre;
}