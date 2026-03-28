package com.yomna.evenements.service;

import com.yomna.evenements.dto.EvenementDTO;
import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;
import org.springframework.data.domain.Page;
import java.util.List;

public interface EvenementService {

    // ─── DTO ───
    EvenementDTO saveEvenement(Evenement ev);
    EvenementDTO getEvenement(Long id);
    List<EvenementDTO> getAllEvenements();
    EvenementDTO convertEntityToDto(Evenement evenement);
    Evenement convertDtoToEntity(EvenementDTO evenementDto);

    // ─── existants ───
    Evenement getEvenementEntity(Long id); // ← pour le controller HTML
    Evenement updateEvenement(Evenement ev);
    void deleteEvenement(Evenement ev);
    void deleteEvenementById(Long id);
    Page<Evenement> getAllEvenementsParPage(int page, int size);

    // ─── Objectif 8 ───
    List<Evenement> findByNomEvenement(String nom);
    List<Evenement> findByNomEvenementContains(String nom);
    List<Evenement> findByNomLieu(String nom, String lieu);
    List<Evenement> findByGenre(Genre genre);
    List<Evenement> findByGenreIdGenre(Long id);
    List<Evenement> findByOrderByNomEvenementAsc();
    List<Evenement> trierEvenementsNomLieu();
}