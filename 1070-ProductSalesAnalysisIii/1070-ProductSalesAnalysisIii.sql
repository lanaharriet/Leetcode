-- Last updated: 12/28/2026, 12:00:14 PM
# Write your MySQL query statement below
select product_id, year as first_year, quantity, price 
from sales where (product_id, year) in (
    select product_id, min(year)
    from sales
    group by product_id
)