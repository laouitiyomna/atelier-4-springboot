package com.yomna.evenements.controllers;

import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.service.EvenementService;
import com.yomna.evenements.service.GenreService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.ParseException;
import java.text.SimpleDateFormat;

@Controller
public class EvenementController {

    private final EvenementService evenementService;
    private final GenreService genreService;

    public EvenementController(EvenementService evenementService, GenreService genreService) {
        this.evenementService = evenementService;
        this.genreService = genreService;
    }

    @GetMapping(value = "/")
    public String welcome() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) throws ServletException {
        request.logout();
        return "redirect:/login";
    }

    @RequestMapping("/ListeEvenements")
    public String listeEvenements(ModelMap modelMap,
                                  @RequestParam(name = "page", defaultValue = "0") int page,
                                  @RequestParam(name = "size", defaultValue = "3") int size) {
        Page<Evenement> pageEvenements = evenementService.getAllEvenementsParPage(page, size);
        modelMap.addAttribute("listeEvenements", pageEvenements.getContent());
        modelMap.addAttribute("pages", new int[pageEvenements.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeEvenements";
    }

    @RequestMapping("/supprimerEvenement")
    public String supprimerEvenement(@RequestParam("id") Long id,
                                     @RequestParam(name = "page", defaultValue = "0") int page,
                                     @RequestParam(name = "size", defaultValue = "3") int size) {
        evenementService.deleteEvenementById(id);
        return "redirect:/ListeEvenements?page=" + page + "&size=" + size;
    }

    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap) {
        modelMap.addAttribute("evenement", new Evenement());
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("genres", genreService.getAllGenres());
        modelMap.addAttribute("page", 0);
        modelMap.addAttribute("size", 3);
        return "formEvenement";
    }

    @RequestMapping("/saveEvenement")
    public String saveEvenement(@Valid @ModelAttribute("evenement") Evenement evenement,
                                BindingResult bindingResult,
                                @RequestParam("date") String date,
                                @RequestParam(name = "idGenre", required = false) Long idGenre,
                                @RequestParam(name = "page", defaultValue = "0") int page,
                                @RequestParam(name = "size", defaultValue = "3") int size,
                                ModelMap modelMap) throws ParseException {
        if (bindingResult.hasErrors()) {
            modelMap.addAttribute("mode", evenement.getIdEvenement() == null ? "new" : "edit");
            modelMap.addAttribute("genres", genreService.getAllGenres());
            modelMap.addAttribute("page", page);
            modelMap.addAttribute("size", size);
            return "formEvenement";
        }
        evenement.setDateEvenement(new SimpleDateFormat("yyyy-MM-dd").parse(date));
        if (idGenre != null) {
            evenement.setGenre(genreService.getGenre(idGenre));
        }
        boolean isNew = evenement.getIdEvenement() == null;
        evenementService.saveEvenement(evenement);
        int currentPage;
        if (isNew) {
            Page<Evenement> evs = evenementService.getAllEvenementsParPage(page, size);
            currentPage = Math.max(evs.getTotalPages() - 1, 0);
        } else {
            currentPage = page;
        }
        return "redirect:/ListeEvenements?page=" + currentPage + "&size=" + size;
    }

    @RequestMapping("/modifierEvenement")
    public String modifierEvenement(@RequestParam("id") Long id,
                                    @RequestParam(name = "page", defaultValue = "0") int page,
                                    @RequestParam(name = "size", defaultValue = "3") int size,
                                    ModelMap modelMap) {
        modelMap.addAttribute("evenement", evenementService.getEvenementEntity(id));
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("genres", genreService.getAllGenres());
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formEvenement";
    }
}