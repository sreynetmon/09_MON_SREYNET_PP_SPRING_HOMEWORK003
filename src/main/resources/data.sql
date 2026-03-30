INSERT INTO venues (venue_name, location)
VALUES ('Grand Hall', 'Phnom Penh, Cambodia'),
       ('Riverside Pavilion', 'Siem Reap, Cambodia'),
       ('Lotus Garden', 'Battambang, Cambodia'),
       ('Skyline Rooftop', 'Phnom Penh, Cambodia'),
       ('Emerald Conference Center', 'Sihanoukville, Cambodia');


INSERT INTO events (event_name, event_date, venue_id)
VALUES ('Tech Conference 2026', '2026-05-15 09:00:00', 1),
       ('Music Festival', '2026-06-20 18:00:00', 2),
       ('Art Exhibition', '2026-04-10 10:00:00', 3),
       ('Startup Meetup', '2026-03-30 14:00:00', 4),
       ('Food Carnival', '2026-07-05 12:00:00', 5);


INSERT INTO attendees (attendee_name, email)
VALUES ('Sophea Chhay', 'sophea.chhay@example.com'),
       ('Rithy Kim', 'rithy.kim@example.com'),
       ('Sokly Heng', 'sokly.heng@example.com'),
       ('Vanna Ly', 'vanna.ly@example.com'),
       ('Piseth Chan', 'piseth.chan@example.com');

