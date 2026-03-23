package com.prateek.github_report.service;

import com.prateek.github_report.client.GitHubClient;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReportService {

    private final GitHubClient gitHubClient;

    public ReportService(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    public Map<String, List<String>> generateReport(String org) {

        Map<String, List<String>> result = new HashMap<>();

        List<Map<String, Object>> repos = gitHubClient.getRepos(org);

        for (Map<String, Object> repo : repos) {
            String repoName = (String) repo.get("name");

            List<Map<String, Object>> users =
                    gitHubClient.getCollaborators(org, repoName);

            for (Map<String, Object> user : users) {
                String username = (String) user.get("login");

                result.putIfAbsent(username, new ArrayList<>());
                result.get(username).add(repoName);
            }
        }

        return result;
    }
}