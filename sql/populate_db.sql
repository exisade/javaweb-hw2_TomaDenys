DELETE FROM project_workers;
DELETE FROM projects;
DELETE FROM workers;
DELETE FROM clients;

INSERT INTO clients (name, email) VALUES ('Acme Corporation', 'contact@acme.com');
INSERT INTO clients (name, email) VALUES ('Globex Inc', 'info@globex.com');
INSERT INTO clients (name, email) VALUES ('Initech', 'sales@initech.com');
INSERT INTO clients (name, email) VALUES ('Umbrella Corp', 'hello@umbrella.com');
INSERT INTO clients (name, email) VALUES ('Soylent Ltd', 'contact@soylent.com');

INSERT INTO workers (name, position, salary) VALUES ('Ivan Petrov', 'Developer', 2200.00);
INSERT INTO workers (name, position, salary) VALUES ('Olena Kovalenko', 'Developer', 2400.00);
INSERT INTO workers (name, position, salary) VALUES ('Andriy Bondarenko', 'Tester', 1800.00);
INSERT INTO workers (name, position, salary) VALUES ('Maria Shevchenko', 'Analyst', 2100.00);
INSERT INTO workers (name, position, salary) VALUES ('Petro Melnyk', 'Developer', 2600.00);
INSERT INTO workers (name, position, salary) VALUES ('Nataliya Tkachenko', 'Manager', 3000.00);
INSERT INTO workers (name, position, salary) VALUES ('Dmytro Kravchuk', 'Tester', 1900.00);
INSERT INTO workers (name, position, salary) VALUES ('Kateryna Moroz', 'Analyst', 2200.00);

INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Website Redesign', 1, '2024-01-10', '2024-04-15');
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Mobile Banking App', 1, '2024-02-01', NULL);
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Inventory System', 2, '2023-11-01', '2024-03-01');
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('CRM Migration', 3, '2024-03-01', NULL);
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Data Warehouse', 3, '2023-09-15', '2024-01-20');
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Support Portal', 3, '2024-04-01', NULL);
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Security Audit', 4, '2024-01-05', '2024-02-05');
INSERT INTO projects (name, client_id, start_date, end_date) VALUES ('Internal Dashboard', 5, '2024-02-20', NULL);

INSERT INTO project_workers (project_id, worker_id) VALUES (1, 1);
INSERT INTO project_workers (project_id, worker_id) VALUES (1, 2);
INSERT INTO project_workers (project_id, worker_id) VALUES (1, 3);
INSERT INTO project_workers (project_id, worker_id) VALUES (2, 2);
INSERT INTO project_workers (project_id, worker_id) VALUES (2, 5);
INSERT INTO project_workers (project_id, worker_id) VALUES (2, 6);
INSERT INTO project_workers (project_id, worker_id) VALUES (3, 1);
INSERT INTO project_workers (project_id, worker_id) VALUES (3, 4);
INSERT INTO project_workers (project_id, worker_id) VALUES (4, 5);
INSERT INTO project_workers (project_id, worker_id) VALUES (4, 6);
INSERT INTO project_workers (project_id, worker_id) VALUES (4, 7);
INSERT INTO project_workers (project_id, worker_id) VALUES (5, 4);
INSERT INTO project_workers (project_id, worker_id) VALUES (5, 8);
-- projects 6, 7, 8 intentionally left without assigned workers
