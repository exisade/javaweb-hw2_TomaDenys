SELECT c.name AS client_name, COUNT(p.id) AS project_count
FROM clients c
JOIN projects p ON p.client_id = c.id
GROUP BY c.id, c.name
HAVING COUNT(p.id) = (
    SELECT MAX(project_count)
    FROM (
        SELECT COUNT(*) AS project_count
        FROM projects
        GROUP BY client_id
    ) client_totals
)
ORDER BY c.name
