/* 1. Show the full content and all columns of the table people */
SELECT * FROM people;

/*2. Select all people that are from the USA*/
SELECT * FROM people where country='USA';

/*3. Select all people that don’t live in Springfield */
SELECT * FROM people where town <> 'Springfield';

/*4. Select all people that are married and live in Germany*/
SELECT * FROM people where country='Deutschland' and married='Y';

/*5. Select the birthday of Peter Parker*/
SELECT birthday from people where last_name='Parker' and first_name='Peter';

/*6. Select first and last name of all people that are born on 16.3.1981 or after*/
select first_name, last_name, birthday from people where birthday > '1981-03-15';

/*7 Select the distinct list of towns of all people that are born before 29.5.1951 */
select distinct town from people where birthday < '1951-05-29';

/*8. Select first and last name of all people that live in a town that ends in ‘hausen’ */
select first_name, last_name, town from people where town like '%hausen';

