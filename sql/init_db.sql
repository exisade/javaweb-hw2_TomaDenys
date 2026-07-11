DROP TABLE IF EXISTS project_workers;
DROP TABLE IF EXISTS projects;
DROP TABLE IF EXISTS workers;
DROP TABLE IF EXISTS clients;

CREATE TABLE clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);

CREATE TABLE workers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    position VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL
);

CREATE TABLE projects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    client_id INT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    CONSTRAINT fk_projects_client FOREIGN KEY (client_id) REFERENCES clients (id)
);

CREATE TABLE project_workers (
    project_id INT NOT NULL,
    worker_id INT NOT NULL,
    PRIMARY KEY (project_id, worker_id),
    CONSTRAINT fk_project_workers_project FOREIGN KEY (project_id) REFERENCES projects (id),
    CONSTRAINT fk_project_workers_worker FOREIGN KEY (worker_id) REFERENCES workers (id)
);
