package com.portfolio.portoflio.project;


import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, unique = true, length = 150)
    private String slug;

    @Column(nullable = false, length = 500)
    private String summary;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "repo_url")
    private String repoUrl;

    @Column(name = "live_url")
    private String liveUrl;

    @Column(nullable = false)
    private boolean featured;

    @Column(name = "display_order", nullable = false)
    private int displayOrder;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "project_tech_stack", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "technology")
    private List<String> techStact = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Project(){
        //Required by JPA
    }

    public Long getId() {return id;}
    public String getTitle() {return title;}
    public String getSlug() {return slug;}
    public String getSummary() {return summary;}
    public String getDescription() {return description;}
    public String getRepoUrl() {return repoUrl;}
    public String getLiveUrl() {return liveUrl;}
    public boolean isFeatured() {return featured;}
    public int getDisplayOrder() {return displayOrder;}
    public List<String> getTechStack() {return techStact;}
    public OffsetDateTime getCreatedAt() {return createdAt;}
    public OffsetDateTime getUpdatedAt() {return updatedAt;}
}
