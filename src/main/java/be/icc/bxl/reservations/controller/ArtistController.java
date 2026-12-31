package be.icc.bxl.reservations.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.validation.Valid;

import be.icc.bxl.reservations.model.Artist;
import be.icc.bxl.reservations.service.ArtistService;

@Controller
public class ArtistController {

    @Autowired
    private ArtistService service;

    @GetMapping("/artists")
    public String index(Model model) {
        List<Artist> artists = service.getAllArtists();

        model.addAttribute("artists", artists);
        model.addAttribute("title", "Liste des artistes");

        return "artist/index";
    }

    @GetMapping("/artists/{id}")
    public String show(Model model, @PathVariable("id") long id) {

        Artist artist = service.getArtist(id);

        if (artist == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Artiste introuvable");
        }

        model.addAttribute("artist", artist);
        model.addAttribute("title", "Fiche d'un artiste");

        return "artist/show";
    }

    @GetMapping("/artists/{id}/edit")
    public String edit(Model model, @PathVariable("id") long id) {

        Artist artist = service.getArtist(id);

        if (artist == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Artiste introuvable");
        }

        model.addAttribute("artist", artist);

        return "artist/edit";
    }

    @PutMapping("/artists/{id}/edit")
    public String update(
            @Valid @ModelAttribute("artist") Artist artist,
            BindingResult bindingResult,
            @PathVariable("id") long id) {

        if (service.getArtist(id) == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Artiste introuvable");
        }

        artist.setId(id);

        if (bindingResult.hasErrors()) {
            return "artist/edit";
        }

        service.updateArtist(id, artist);

        return "redirect:/artists/" + id;
    }
    @GetMapping("/artists/create")
    public String create(Model model) {

        Artist artist = new Artist("", "");

        model.addAttribute("artist", artist);

        return "artist/create";
    }

    @PostMapping("/artists/create")
    public String store(
            @Valid @ModelAttribute("artist") Artist artist,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "artist/create";
        }

        artist.setId(null);
        service.addArtist(artist);

        return "redirect:/artists/" + artist.getId();
    }
    @DeleteMapping("/artists/{id}")
    public String delete(@PathVariable("id") long id) {

        if (service.getArtist(id) == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Artiste introuvable");
        }

        service.deleteArtist(id);

        return "redirect:/artists";
    }
}
