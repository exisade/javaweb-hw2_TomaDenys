SELECT p.id, p.name, c.name AS client_name, p.start_date, p.end_date
FROM projects p
JOIN clients c ON p.client_id = c.id
ORDER BY p.id
