package com.showpass.showpass_api.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.showpass.showpass_api.model.ShowItem;
import com.showpass.showpass_api.repository.ShowItemRepository;

@Service
public class OmdbService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ShowItemRepository showItemRepository;

    @Value("${omdb.api.key}")
    private String apiKey;

    @Value("${omdb.api.base-url}")
    private String baseUrl;

    public ShowItem fetchAndSaveMovie(String movieTitle) {
        String url = baseUrl + "?t=" + movieTitle + "&apikey=" + apiKey;

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        if (response != null && "True".equalsIgnoreCase((String) response.get("Response"))) {
            ShowItem show = new ShowItem();
            show.setTitle((String) response.get("Title"));
            show.setGenre((String) response.get("Genre"));
            show.setLanguage((String) response.get("Language"));
            show.setCategory("MOVIE");
            show.setPosterUrl((String) response.get("Poster"));
            show.setDescription((String) response.get("Plot"));

            // Rating parse
            try {
                String ratingStr = (String) response.get("imdbRating");
                show.setRating(ratingStr != null ? Double.parseDouble(ratingStr) : 7.0);
            } catch (Exception e) {
                show.setRating(7.0);
            }

            // Runtime parse: "148 min" -> integer & string
            String runtimeStr = (String) response.get("Runtime");
            show.setRuntime(runtimeStr);
            if (runtimeStr != null && runtimeStr.contains(" min")) {
                try {
                    show.setDurationMinutes(Integer.parseInt(runtimeStr.replace(" min", "").trim()));
                } catch (NumberFormatException e) {
                    show.setDurationMinutes(120);
                }
            } else {
                show.setDurationMinutes(120);
            }

            return showItemRepository.save(show);
        }

        throw new RuntimeException("Movie OMDb par nahi mili: " + movieTitle);
    }
}