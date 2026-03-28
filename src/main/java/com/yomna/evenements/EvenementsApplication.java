package com.yomna.evenements;

import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;
import com.yomna.evenements.entities.Role;
import com.yomna.evenements.entities.User;
import com.yomna.evenements.service.EvenementService;
import com.yomna.evenements.service.GenreService;
import com.yomna.evenements.service.UserService;
import jakarta.annotation.PostConstruct;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.text.SimpleDateFormat;
import java.util.List;

@SpringBootApplication
public class EvenementsApplication implements CommandLineRunner {

    @Autowired
    EvenementService evenementService;

    @Autowired
    GenreService genreService;

    @Autowired
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(EvenementsApplication.class, args);
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }


    //@PostConstruct
    //void init_users() {
        //userService.addRole(new Role(null, "ADMIN"));
        //userService.addRole(new Role(null, "AGENT"));
        //userService.addRole(new Role(null, "USER"));

        //userService.saveUser(new User(null, "admin", "123", true, null));
        //userService.saveUser(new User(null, "yomna", "123", true, null));
        //userService.saveUser(new User(null, "user1", "123", true, null));

        //userService.addRoleToUser("admin", "ADMIN");
        //userService.addRoleToUser("yomna", "USER");
        //userService.addRoleToUser("yomna", "AGENT");
        //userService.addRoleToUser("user1", "USER");
    //}

    @Override
    public void run(String... args) throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        // Vider les événements existants
        evenementService.getAllEvenements()
                .forEach(e -> evenementService.deleteEvenementById(e.getIdEvenement()));

        // Ajouter les genres si vides
        if (genreService.getAllGenres().isEmpty()) {
            genreService.saveGenre(new Genre(null, "Musique", null));
            genreService.saveGenre(new Genre(null, "Culture", null));
            genreService.saveGenre(new Genre(null, "Sport", null));
            genreService.saveGenre(new Genre(null, "Cinéma", null));
        }

        // Ajouter les événements
        List<Genre> genres = genreService.getAllGenres();
        Genre musique = genres.get(0);
        Genre culture = genres.get(1);
        Genre cinema  = genres.get(3);

        evenementService.saveEvenement(new Evenement(null, "Concert Jazz",    "Tunis",    sdf.parse("2024-01-15"), "Yomna", musique));
        evenementService.saveEvenement(new Evenement(null, "Salon du Livre",  "Sousse",   sdf.parse("2024-03-10"), "Ahmed", culture));
        evenementService.saveEvenement(new Evenement(null, "Festival Cinema", "Carthage", sdf.parse("2024-05-20"), "Sara",  cinema));
        evenementService.saveEvenement(new Evenement(null, "Rock Night",      "Hammamet", sdf.parse("2024-07-08"), "Sami",  musique));
        evenementService.saveEvenement(new Evenement(null, "Expo Photo",      "Sfax",     sdf.parse("2024-09-12"), "Leila", culture));
    }
}