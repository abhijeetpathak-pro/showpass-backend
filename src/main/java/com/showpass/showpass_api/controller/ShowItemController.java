package com.showpass.showpass_api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.showpass.showpass_api.model.ShowItem;
import com.showpass.showpass_api.service.OmdbService;
import com.showpass.showpass_api.service.ShowItemService;

@RestController
@RequestMapping("/api/shows")
public class ShowItemController {

    @Autowired
    private ShowItemService showItemService;

    @Autowired
    private OmdbService omdbService;

    // Test endpoint: http://localhost:8085/api/shows/hello
    @GetMapping("/hello")
    public String checkApp() {
        return "ShowPass Backend Working Successfully!";
    }

    // Saare shows dekhne ke liye: http://localhost:8085/api/shows
    @GetMapping
    public List<ShowItem> getAllShows() {
        return showItemService.getAllShows();
    }

    @PostMapping
    public ShowItem addShow(@RequestBody ShowItem showItem) {
        return showItemService.addShow(showItem);
    }

    @PostMapping("/fetch/{title}")
    public ShowItem fetchMovieFromOmdb(@PathVariable String title) {
        return omdbService.fetchAndSaveMovie(title);
    }
}