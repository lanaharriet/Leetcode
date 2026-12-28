-- Last updated: 12/28/2026, 12:00:22 PM
# Write your MySQL query statement below
select actor_id, director_id 
from ActorDirector
group by actor_id, director_id 
having count(*)>=3