package Finder;

import java.util.List;


public record MyUserNameGitHub(int total_count,
                               boolean incomplete_results,
                               List<GitHubUserItem> items) {

}
