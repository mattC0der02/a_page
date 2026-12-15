CREATE TABLE projects (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    slug VARCHAR(150) NOT NULL UNIQUE,
    summary VARCHAR(500) NOT NULL,
    description TEXT,
    repo_url VARCHAR(255),
    live_url VARCHAR(255),
    featured BOOLEAN NOT NULL DEFAULT FALSE,
    display_order INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);


CREATE TABLE project_tech_stack (
    project_id BIGINT NOT NULL REFERENCES projects(id) ON DELETE CASCADE,
    technology VARCHAR(150) NOT NULL,
    PRIMARY KEY (project_id, technology)
);

CREATE TABLE skills (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    category VARCHAR(80) NOT NULL,
    proficiency VARCHAR(40) NOT NULL,
    display_order INT NOT NULL DEFAULT 0
);

CREATE TABLE experiences (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    role VARCHAR(150) NOT NULL,
    organization VARCHAR(30) NOT NULL,
    type VARCHAR(100) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    description VARCHAR(150)
);

CREATE TABLE contact_message (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sender_mail VARCHAR(100) NOT NULL,
    sender_name VARCHAR(100) NOT NULL,
    subject VARCHAR(150) NOT NULL,
    message TEXT NOT NULL,
    id_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
)