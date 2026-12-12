CREATE OR REPLACE FUNCTION NthHighestSalary(N INT) RETURNS TABLE (Salary INT) AS $$
BEGIN
  RETURN QUERY (
    -- Write your PostgreSQL query statement below.
    select distinct t.salary
    from (select e.salary, DENSE_RANK() over(order by e.salary desc) as rnk 
    from employee e) t
    where t.rnk = N

  );
END;
$$ LANGUAGE plpgsql;