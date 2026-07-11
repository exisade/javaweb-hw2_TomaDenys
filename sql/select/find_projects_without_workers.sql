SELECT p.id, p.name
FROM projects p
LEFT JOIN project_workers pw ON p.id = pw.project_id
WHERE pw.worker_id IS NULL
ORDER BY p.id
