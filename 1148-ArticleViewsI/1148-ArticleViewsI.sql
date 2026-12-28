-- Last updated: 12/28/2026, 11:59:53 AM
# Write your MySQL query statement below

select distinct author_id as id from Views
where author_id = viewer_id 
order by id;