package com.yomna.evenements.service;

import com.yomna.evenements.dto.EvenementDTO;
import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;
import com.yomna.evenements.repos.EvenementRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EvenementServiceImpl implements EvenementService {

    @Autowired
    private EvenementRepository evenementRepository;

    @Autowired
    ModelMapper modelMapper;

    // ─── DTO ───
    @Override
    public EvenementDTO convertEntityToDto(Evenement evenement) {
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.LOOSE);
        return modelMapper.map(evenement, EvenementDTO.class);
    }

    @Override
    public Evenement convertDtoToEntity(EvenementDTO evenementDto) {
        return modelMapper.map(evenementDto, Evenement.class);
    }

    @Override
    public EvenementDTO saveEvenement(Evenement ev) {
        return convertEntityToDto(evenementRepository.save(ev));
    }

    @Override
    public EvenementDTO getEvenement(Long id) {
        return convertEntityToDto(
                evenementRepository.findById(id).get()
        );
    }

    @Override
    public Evenement getEvenementEntity(Long id) {
        return evenementRepository.findById(id).get();
    }

    @Override
    public List<EvenementDTO> getAllEvenements() {
        return evenementRepository.findAll()
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    // ─── existants ───
    @Override
    public Evenement updateEvenement(Evenement ev) {
        return evenementRepository.save(ev);
    }

    @Override
    public void deleteEvenement(Evenement ev) {
        evenementRepository.delete(ev);
    }

    @Override
    public void deleteEvenementById(Long id) {
        evenementRepository.deleteById(id);
    }

    @Override
    public Page<Evenement> getAllEvenementsParPage(int page, int size) {
        return evenementRepository.findAll(PageRequest.of(page, size));
    }

    // ─── Objectif 8 ───
    @Override
    public List<Evenement> findByNomEvenement(String nom) {
        return evenementRepository.findByNomEvenement(nom);
    }

    @Override
    public List<Evenement> findByNomEvenementContains(String nom) {
        return evenementRepository.findByNomEvenementContains(nom);
    }

    @Override
    public List<Evenement> findByNomLieu(String nom, String lieu) {
        return evenementRepository.findByNomLieu(nom, lieu);
    }

    @Override
    public List<Evenement> findByGenre(Genre genre) {
        return evenementRepository.findByGenre(genre);
    }

    @Override
    public List<Evenement> findByGenreIdGenre(Long id) {
        return evenementRepository.findByGenreIdGenre(id);
    }

    @Override
    public List<Evenement> findByOrderByNomEvenementAsc() {
        return evenementRepository.findByOrderByNomEvenementAsc();
    }

    @Override
    public List<Evenement> trierEvenementsNomLieu() {
        return evenementRepository.trierEvenementsNomLieu();
    }
}