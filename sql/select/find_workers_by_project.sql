SELECT w.id, w.name, w.position, w.salary
FROM workers w
JOIN project_workers pw ON w.id = pw.worker_id
WHERE pw.project_id = ?
ORDER BY w.id
