package com.prateek.github_report.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

@Component
public class GitHubClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String BASE_URL = "https://api.github.com";

    private final String TOKEN = "";

    private HttpHeaders headers() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + TOKEN);
        headers.set("Accept", "application/vnd.github+json");
        return headers;
    }

    public List<Map<String, Object>> getRepos(String org) {
        try {
            String url = BASE_URL + "/orgs/" + org + "/repos";

            HttpEntity<String> entity = new HttpEntity<>(headers());

            ResponseEntity<List> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    List.class
            );

            return response.getBody();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<Map<String, Object>> getCollaborators(String org, String repo) {
        try {
            String url = BASE_URL + "/repos/" + org + "/" + repo + "/contributors";

            HttpEntity<String> entity = new HttpEntity<>(headers());

            ResponseEntity<List> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    List.class
            );

            return response.getBody();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}