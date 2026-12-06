-- Q1: Every room with confirmed booking count and total confirmed booked value.
SELECT r.id, r.room_number, r.room_type,
       COUNT(b.id) FILTER (WHERE LOWER(b.status) = 'confirmed') AS confirmed_booking_count,
       COALESCE(SUM(b.totalprice) FILTER (WHERE LOWER(b.status) = 'confirmed'), 0)
           AS total_confirmed_booked_value
FROM rooms r
LEFT JOIN bookings b ON b.room_id = r.id
GROUP BY r.id, r.room_number, r.room_type
ORDER BY r.id;

-- Q2: Guests with more than one booking (all statuses).
SELECT g.id AS guest_id, g.firstname, g.lastname, COUNT(b.id) AS booking_count
FROM guests g
JOIN bookings b ON b.guest_id = g.id
GROUP BY g.id, g.firstname, g.lastname
HAVING COUNT(b.id) > 1
ORDER BY g.id;

-- Q3: Rooms free for nights March 12 and March 13; checkout on March 14 frees room.
-- Occupied interval is [checkin, checkout); cancelled and invalid date ranges excluded.
SELECT r.id, r.room_number, r.room_type
FROM rooms r
WHERE NOT EXISTS (
 SELECT 1
 FROM bookings b
 WHERE b.room_id = r.id
   AND LOWER(b.status) = 'confirmed'
   AND b.checkout > b.checkin
   AND b.checkin < DATE '2026-03-14'
   AND b.checkout > DATE '2026-03-12'
)
ORDER BY r.id;

SELECT
    id AS booking_id,
    room_id,
    guest_id,
    checkin,
    checkout,
    status
FROM bookings
WHERE checkout <= checkin
ORDER BY id;