SELECT p.patient_id,p.patient_name,p.age,DATEDIFF(MIN(n.test_date),MIN(t.test_date)) AS recovery_time
FROM patients p
JOIN covid_tests t ON p.patient_id=t.patient_id AND t.result='Positive'
JOIN covid_tests n ON p.patient_id=n.patient_id AND n.result='Negative' AND n.test_date>t.test_date
GROUP BY p.patient_id,p.patient_name,p.age
ORDER BY recovery_time,p.patient_name;