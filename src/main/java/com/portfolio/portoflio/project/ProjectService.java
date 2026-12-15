package com.portfolio.portoflio.project;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }

    public List<ProjectSummary> getAllProjects(){
        return projectRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::toSummary)
                .toList();
    }

    private ProjectSummary toSummary(Project project){
        return new ProjectSummary(
                project.getId(),
                project.getTitle(),
                project.getSlug(),
                project.getSummary(),
                List.copyOf(project.getTechStack()),
                project.getRepoUrl()
        );
    }
}
