# Write your MySQL query statement below

select w1.id
from weather w
join weather w1
on w1.recordDate = DATE_ADD(w.recordDate, INTERVAL 1 DAY)
where w.temperature <w1.temperature;