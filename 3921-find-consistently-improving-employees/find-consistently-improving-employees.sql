WITH t AS (
    SELECT employee_id,review_date,rating,
           ROW_NUMBER() OVER(PARTITION BY employee_id ORDER BY review_date DESC) AS rn
    FROM performance_reviews
),
r AS (
    SELECT employee_id,
           MAX(CASE WHEN rn=1 THEN rating END) AS a,
           MAX(CASE WHEN rn=2 THEN rating END) AS b,
           MAX(CASE WHEN rn=3 THEN rating END) AS c
    FROM t
    WHERE rn<=3
    GROUP BY employee_id
    HAVING COUNT(*)=3
)
SELECT e.employee_id,e.name,r.a-r.c AS improvement_score
FROM r
JOIN employees e ON e.employee_id=r.employee_id
WHERE r.c<r.b AND r.b<r.a
ORDER BY improvement_score DESC,e.name;