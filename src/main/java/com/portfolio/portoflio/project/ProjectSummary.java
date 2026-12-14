package com.portfolio.portoflio.project;

import java.util.List;

public record ProjectSummary(
        Long Id,
        String title,
        String slug,
        String summary,
        List<String> techStack,
        String repoUrl
) {
}
