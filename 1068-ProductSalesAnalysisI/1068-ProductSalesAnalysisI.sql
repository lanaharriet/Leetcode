-- Last updated: 12/28/2026, 12:00:19 PM
# Write your MySQL query statement below
SELECT product_name,year,price FROM Product p INNER JOIN
Sales s ON p.product_id = s.product_id