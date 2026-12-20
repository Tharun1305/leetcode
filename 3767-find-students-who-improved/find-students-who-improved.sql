WITH cte AS (
SELECT student_id,subject,score,
FIRST_VALUE(score) OVER(PARTITION BY student_id,subject ORDER BY exam_date) AS f,
FIRST_VALUE(score) OVER(PARTITION BY student_id,subject ORDER BY exam_date DESC) AS l,
ROW_NUMBER() OVER(PARTITION BY student_id,subject ORDER BY exam_date) AS r
FROM Scores
)
SELECT student_id,subject,f AS first_score,l AS latest_score
FROM cte
WHERE r=1 AND f<l;