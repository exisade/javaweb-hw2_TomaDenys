SELECT position, AVG(salary) AS average_salary
FROM workers
GROUP BY position
ORDER BY position
