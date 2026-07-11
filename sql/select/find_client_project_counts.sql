SELECT c.name AS client_name, COUNT(p.id) AS project_count
FROM clients c
LEFT JOIN projects p ON p.client_id = c.id
GROUP BY c.id, c.name
ORDER BY project_count DESC, c.name
