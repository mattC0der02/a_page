package com.portfolio.portoflio.project;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    @GetMapping
    public List<ProjectSummary> getAllProjects(){
        return List.of(
                new ProjectSummary(
                        1L,
                        "Portfolio backend API",
                        "aa",
                        "bb",
                        List.of("cc", "dd"),
                        "ee"
                )
        );
    }
}
