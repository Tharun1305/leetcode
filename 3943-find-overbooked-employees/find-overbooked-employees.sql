WITH weekly AS (
    SELECT employee_id,YEARWEEK(meeting_date,3) AS wk,
           SUM(duration_hours) AS hours
    FROM meetings
    GROUP BY employee_id,YEARWEEK(meeting_date,3)
    HAVING SUM(duration_hours)>20
)
SELECT e.employee_id,e.employee_name,e.department,
       COUNT(*) AS meeting_heavy_weeks
FROM weekly w
JOIN employees e ON e.employee_id=w.employee_id
GROUP BY e.employee_id,e.employee_name,e.department
HAVING COUNT(*)>=2
ORDER BY meeting_heavy_weeks DESC,e.employee_name;