INSERT INTO projects (title, slug, summary, description, repo_url, featured, display_order)
VALUES (
        'aa',
        'bb',
        'cc',
        'dd',
        'ee',
        TRUE,
        1
       );

INSERT INTO project_tech_stack(project_id, technology)
VALUES (1, 'java21'), (1, 'spring'), (1, 'postgres');