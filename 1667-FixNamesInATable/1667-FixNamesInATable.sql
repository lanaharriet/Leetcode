-- Last updated: 12/28/2026, 11:58:29 AM
# Write your MySQL query statement below
SELECT Users.user_id , CONCAT(UPPER(SUBSTR(Users.name,1,1)),LOWER(SUBSTR(Users.name,2))) AS name 
FROM Users
ORDER BY
Users.user_id ASC