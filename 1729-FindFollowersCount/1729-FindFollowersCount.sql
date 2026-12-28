-- Last updated: 12/28/2026, 11:58:16 AM
# Write your MySQL query statement below
SELECT 
    user_id, 
    COUNT(follower_id) AS followers_count
FROM 
    Followers
GROUP BY 
    user_id
ORDER BY 
    user_id ASC;