package com.showpass.showpass_api.config;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.showpass.showpass_api.model.ShowItem;
import com.showpass.showpass_api.model.Showtime;
import com.showpass.showpass_api.model.Theater;
import com.showpass.showpass_api.repository.ShowItemRepository;
import com.showpass.showpass_api.repository.ShowtimeRepository;
import com.showpass.showpass_api.repository.TheaterRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final String API_KEY = "M7jwvxaNgebtsCD6KicYl2rGkq2mH6kvNmGD3oHR";

    @Autowired
    private ShowItemRepository showItemRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private ShowtimeRepository showtimeRepository;

    @Override
    public void run(String... args) throws Exception {
        if (showItemRepository.count() > 0) {
            return;
        }

        // 1. Theater create karein
        Theater theater = new Theater();
        theater.setName("PVR Cinemas - Screen 1");
        theater.setCity("Delhi NCR");
        theater.setAddress("Grand Mall, Main Road");
        theater = theaterRepository.save(theater);

        // 2. Watchmode API Call
        RestTemplate restTemplate = new RestTemplate();
        String listUrl = "https://api.watchmode.com/v1/list-titles/?apiKey=" + API_KEY + "&types=movie&limit=15";

        try {
            Map<String, Object> listResponse = restTemplate.getForObject(listUrl, Map.class);
            if (listResponse != null && listResponse.containsKey("titles")) {
                List<Map<String, Object>> titles = (List<Map<String, Object>>) listResponse.get("titles");

                for (Map<String, Object> item : titles) {
                    Object idObj = item.get("id");
                    if (idObj == null) continue;

                    // 3. Movie details fetch
                    String detailsUrl = "https://api.watchmode.com/v1/title/" + idObj + "/details/?apiKey=" + API_KEY;
                    Map<String, Object> details = restTemplate.getForObject(detailsUrl, Map.class);

                    if (details != null) {
                        ShowItem showItem = new ShowItem();
                        showItem.setTitle((String) details.getOrDefault("title", "Untitled"));
                        showItem.setDescription((String) details.getOrDefault("plot_overview", "No description available."));
                        showItem.setPosterUrl((String) details.getOrDefault("poster", "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba"));
                        
                        Object rating = details.get("user_rating");
                        showItem.setRating(rating != null ? Double.parseDouble(rating.toString()) : 7.5);
                        
                        // Runtime & durationMinutes parse
                        Object runtimeObj = details.get("runtime_minutes");
                        int duration = 120;
                        if (runtimeObj != null) {
                            try {
                                duration = Integer.parseInt(runtimeObj.toString());
                            } catch (Exception ignored) {}
                        }
                        showItem.setDurationMinutes(duration);
                        showItem.setRuntime(duration + " mins");
                        
                        // Default categories aur non-null values
                        showItem.setGenre("Drama");
                        showItem.setCategory("MOVIE");
                        showItem.setLanguage("English");

                        ShowItem savedItem = showItemRepository.save(showItem);

                        // 4. Showtimes add karein
                        Showtime st1 = new Showtime(savedItem, theater, LocalDateTime.now().plusHours(2), 250.0, 1);
                        Showtime st2 = new Showtime(savedItem, theater, LocalDateTime.now().plusHours(5), 350.0, 1);

                        showtimeRepository.save(st1);
                        showtimeRepository.save(st2);
                    }
                }
                System.out.println(">>> Watchmode Movies & Showtimes seeded successfully!");
            }
        } catch (Exception e) {
            System.err.println("Seeding error: " + e.getMessage());
        }
    }
}