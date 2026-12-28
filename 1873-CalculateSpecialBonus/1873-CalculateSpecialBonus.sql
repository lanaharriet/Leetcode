-- Last updated: 12/28/2026, 11:57:59 AM
# Write your MySQL query statement below
    select employee_id , salary * ( employee_id%2 ) * ( name not like 'M%') as bonus
    from employees
    order by employee_id;