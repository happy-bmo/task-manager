package com.project.taskmanagerdemo.client;

import com.project.taskmanagerdemo.dto.contribution.GithubContributionsResponse;
import com.project.taskmanagerdemo.dto.request.GithubGraphQLRequest;
import com.project.taskmanagerdemo.dto.project.GithubProjectsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.OffsetDateTime;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class GithubClient {
    private static final String PINNED_REPOSITORIES_QUERY = """
            query GetPinnedRepositories($login: String!) {
              user(login: $login) {
                pinnedItems(first: 6, types: REPOSITORY) {
                  nodes {
                    ... on Repository {
                      name
                      description
                      url
                      stargazerCount
                      forkCount
                      primaryLanguage {
                        name
                        color
                      }
                    }
                  }
                }
              }
            }
            """;
    private static final String CONTRIBUTION_CALENDAR_QUERY = """
            query GetContributions(
                        $login: String!
                        $from: DateTime!
                        $to: DateTime!
                      ) {
                        user(login: $login) {
                          login
                          contributionsCollection(from: $from, to: $to) {
                            contributionCalendar {
                              totalContributions
                              weeks {
                                contributionDays {
                                  date
                                  contributionCount
                                  color
                                }
                              }
                            }
                          }
                        }
                      }
            """;

    private final RestClient restClient;

    public GithubProjectsResponse getPinnedRepositories(String username) {
        var request = new GithubGraphQLRequest(
                PINNED_REPOSITORIES_QUERY,
                Map.of("login", username)
        );

        return restClient.post()
                .body(request)
                .retrieve()
                .body(GithubProjectsResponse.class);
    }


    public GithubContributionsResponse getContributions(String username, OffsetDateTime from, OffsetDateTime to) {
        var request = new GithubGraphQLRequest(
                CONTRIBUTION_CALENDAR_QUERY,
                Map.of("login", username, "from", from, "to", to)
        );

        return restClient.post()
                .body(request)
                .retrieve()
                .body(GithubContributionsResponse.class);
    }
}