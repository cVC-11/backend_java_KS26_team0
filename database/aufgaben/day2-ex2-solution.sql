/*9. Select all people that were born in the Nineties*/
SELECT * FROM people where birthday between '1990-01-01' and '2000-01-01';

/*10.  select all people that live in the ‘USA’ or that are Married */
SELECT * FROM people where married='Y' OR country='USA';

/*11. Select all people that don’t live in USA, China or Canada */
SELECT * FROM people where country not in ('USA', 'China','Canada');

/*12. Select all people that are (married and that are younger than 40) or That are (from the USA and older than 30) */
SELECT * FROM people where (married ='Y' and TO_DATE(birthday, 'YYYY-MM-DD') > CURRENT_DATE - INTERVAL'40 year') OR (country='USA' AND TO_DATE(birthday, 'YYYY-MM-DD') < CURRENT_DATE - INTERVAL'30 year')

/*13. Select first names that end with the lower-case letter ‘G’ */
SELECT DISTINCT first_name from people where first_name like '%g';

/*14. Select first names that end with the lower-case letter ‘G’ and that have 4 letters */
SELECT first_name from people where first_name like '%g' and LENGTH(first_name) = 4; 

/*15. Select all people and sort ascending by age */
select * from people order by birthday desc;