SELECT ip,COUNT(*) AS invalid_count
FROM logs
WHERE ip NOT REGEXP '^([1-9][0-9]{0,2}|0)(\\.([1-9][0-9]{0,2}|0)){3}$'
OR ip REGEXP '(^|\\.)([0-9]{4,}|[0-9]*[1-9][0-9]{3,})(\\.|$)'
OR ip REGEXP '(^|\\.)0[0-9]+(\\.|$)'
OR ip REGEXP '(^|\\.)(25[6-9]|2[6-9][0-9]|[3-9][0-9]{2})(\\.|$)'
GROUP BY ip
ORDER BY invalid_count DESC,ip DESC;