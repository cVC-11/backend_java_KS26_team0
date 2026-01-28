-- Challenge 1: Select all customers without orders
SELECT k.* 
FROM KUNDE k 
LEFT JOIN BESTELLUNG b ON k.KUNDE_ID = b.KUNDE_ID 
WHERE b.KUNDE_ID IS NULL;

-- Challenge 2: Select all customers who have exactly two orders
SELECT k.*, COUNT(b.BESTELLUNG_ID) as order_count
FROM KUNDE k 
INNER JOIN BESTELLUNG b ON k.KUNDE_ID = b.KUNDE_ID 
GROUP BY k.KUNDE_ID, k.NACHNAME, k.VORNAME, k.PLZ, k.WOHNORT, k.LAND, k.TELEFON, k.EMAIL, k.ANREDE, k.ANLAGE_DATUM_STR, k.ADRESSE, k.LAST_UPDATE_STR
HAVING COUNT(b.BESTELLUNG_ID) = 2;

-- Challenge 3: Select all articles with their names, sum of ordered amount, and sum of actual selling prices
-- Sorted by ordered amount (descending)
SELECT 
    a.ARTIKEL_ID,
    a.ARTIKELBEZEICHNUNG,
    SUM(bp.MENGE) as total_ordered_amount,
    SUM(bp.MENGE * bp.PREIS) as total_actual_selling_price
FROM ARTIKEL a
LEFT JOIN BESTELLPOSITION bp ON a.ARTIKEL_ID = bp.ARTIKEL_ID
GROUP BY a.ARTIKEL_ID, a.ARTIKELBEZEICHNUNG
ORDER BY total_ordered_amount DESC;

-- Challenge 4: Select all customers with ID and full name, order dates, and article-ids for each order
SELECT 
    k.KUNDE_ID,
    k.VORNAME || ' ' || k.NACHNAME as full_name,
    b.BESTELLDATUM_STR as order_date,
    bp.ARTIKEL_ID
FROM KUNDE k
INNER JOIN BESTELLUNG b ON k.KUNDE_ID = b.KUNDE_ID
INNER JOIN BESTELLPOSITION bp ON b.BESTELLUNG_ID = bp.BESTELLUNG_ID
ORDER BY k.KUNDE_ID, b.BESTELLDATUM_STR, bp.ARTIKEL_ID;

-- Challenge 5: Repeat challenge 4 but include customers with no orders as well
SELECT 
    k.KUNDE_ID,
    k.VORNAME || ' ' || k.NACHNAME as full_name,
    b.BESTELLDATUM_STR as order_date,
    bp.ARTIKEL_ID
FROM KUNDE k
LEFT JOIN BESTELLUNG b ON k.KUNDE_ID = b.KUNDE_ID
LEFT JOIN BESTELLPOSITION bp ON b.BESTELLUNG_ID = bp.BESTELLUNG_ID
ORDER BY k.KUNDE_ID, b.BESTELLDATUM_STR, bp.ARTIKEL_ID;
