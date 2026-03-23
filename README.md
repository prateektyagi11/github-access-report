# GitHub Access Report Service

## Overview
This project is a Spring Boot application that connects to the GitHub API and generates a report showing which users have access to which repositories within a given organization.

## Features
- Fetch repositories of an organization
- Fetch contributors for each repository
- Generate user-to-repository mapping
- Expose REST API endpoint

## API Endpoint
GET /api/access-report?org=ORG_NAME

Example:
http://localhost:8080/api/access-report?org=spring-projects

## Tech Stack
- Java
- Spring Boot
- RestTemplate
- GitHub API

## How to Run
1. Clone the repo
2. Open in IntelliJ
3. Add your GitHub token in GitHubClient.java
4. Run the application
5. Open browser and hit the API endpoint

## Notes
- Contributors API is used instead of collaborators (due to permission limits)
- Some repositories may be skipped if access is restricted