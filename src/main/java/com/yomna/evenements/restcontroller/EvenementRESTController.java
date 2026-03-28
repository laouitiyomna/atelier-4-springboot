package com.yomna.evenements.restcontroller;

import com.yomna.evenements.dto.EvenementDTO;
import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.service.EvenementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evenements")
public class EvenementRESTController {

    @Autowired
    EvenementService evenementService;

    @RequestMapping(method = RequestMethod.GET)
    public List<EvenementDTO> getAllEvenements() {
        return evenementService.getAllEvenements();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public EvenementDTO getEvenementById(@PathVariable("id") Long id) {
        return evenementService.getEvenement(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public EvenementDTO createEvenement(@RequestBody Evenement evenement) {
        return evenementService.saveEvenement(evenement);
    }
}