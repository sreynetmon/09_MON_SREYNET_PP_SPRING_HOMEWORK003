CREATE DATABASE hw3_restapi_db;

CREATE TABLE venues (
                        venue_id SERIAL PRIMARY KEY,
                        venue_name VARCHAR(100) NOT NULL,
                        location VARCHAR(255)
);

CREATE TABLE events (
                        event_id SERIAL PRIMARY KEY,
                        event_name VARCHAR(255) NOT NULL,
                        event_date TIMESTAMP NOT NULL,
                        venue_id INT REFERENCES venues(venue_id)
                            ON DELETE CASCADE
                            ON UPDATE CASCADE
                                                NOT NULL
);

CREATE TABLE attendees (
                           attendee_id SERIAL PRIMARY KEY,
                           attendee_name VARCHAR(100) NOT NULL,
                           email VARCHAR(255) UNIQUE NOT NULL
);


CREATE TABLE event_attendee (
                                attendee_id INT REFERENCES attendees(attendee_id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE ,
                                event_id INT REFERENCES events(event_id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,
                                PRIMARY KEY (attendee_id, event_id)
);