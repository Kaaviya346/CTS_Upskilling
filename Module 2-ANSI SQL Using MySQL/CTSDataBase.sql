-- RESET DATABASE

CREATE DATABASE IF NOT EXISTS EventDB;
USE EventDB;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS Resources;
DROP TABLE IF EXISTS Feedback;
DROP TABLE IF EXISTS Registrations;
DROP TABLE IF EXISTS Sessions;
DROP TABLE IF EXISTS Events;
DROP TABLE IF EXISTS Users;

SET FOREIGN_KEY_CHECKS = 1;


-- TABLE CREATION

CREATE TABLE Users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    city VARCHAR(100) NOT NULL,
    registration_date DATE NOT NULL
);

CREATE TABLE Events (
    event_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    city VARCHAR(100) NOT NULL,
    start_date DATETIME NOT NULL,
    end_date DATETIME NOT NULL,
    status ENUM('upcoming','completed','cancelled') NOT NULL,
    organizer_id INT,
    FOREIGN KEY (organizer_id) REFERENCES Users(user_id)
);

CREATE TABLE Sessions (
    session_id INT PRIMARY KEY AUTO_INCREMENT,
    event_id INT,
    title VARCHAR(200) NOT NULL,
    speaker_name VARCHAR(100) NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

CREATE TABLE Registrations (
    registration_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    event_id INT,
    registration_date DATE NOT NULL,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

CREATE TABLE Feedback (
    feedback_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    event_id INT,
    rating INT,
    comments TEXT,
    feedback_date DATE NOT NULL,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (event_id) REFERENCES Events(event_id),
    CHECK (rating BETWEEN 1 AND 5)
);

CREATE TABLE Resources (
    resource_id INT PRIMARY KEY AUTO_INCREMENT,
    event_id INT,
    resource_type ENUM('pdf','image','link') NOT NULL,
    resource_url VARCHAR(255) NOT NULL,
    uploaded_at DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);


 -- SAMPLE DATA 

INSERT INTO Users (full_name,email,city,registration_date) VALUES
('Alice Johnson','alice@example.com','New York','2024-12-01'),
('Bob Smith','bob@example.com','Los Angeles','2024-12-05'),
('Charlie Lee','charlie@example.com','Chicago','2024-12-10'),
('Diana King','diana@example.com','New York','2025-01-15'),
('Ethan Hunt','ethan@example.com','Los Angeles','2025-02-01');

INSERT INTO Events (title,description,city,start_date,end_date,status,organizer_id) VALUES
('Tech Innovators Meetup','Tech meetup','New York','2025-06-10 10:00:00','2025-06-10 16:00:00','upcoming',1),
('AI & ML Conference','AI event','Chicago','2025-05-15 09:00:00','2025-05-15 17:00:00','completed',3),
('Frontend Bootcamp','Frontend training','Los Angeles','2025-07-01 10:00:00','2025-07-03 16:00:00','upcoming',2);

INSERT INTO Sessions (event_id,title,speaker_name,start_time,end_time) VALUES
(1,'Opening Keynote','Dr. Tech','2025-06-10 10:00:00','2025-06-10 11:00:00'),
(1,'Future Web Dev','Alice Johnson','2025-06-10 11:15:00','2025-06-10 12:30:00'),
(2,'AI in Healthcare','Charlie Lee','2025-05-15 09:30:00','2025-05-15 11:00:00'),
(3,'Intro HTML5','Bob Smith','2025-07-01 10:00:00','2025-07-01 12:00:00');

INSERT INTO Registrations (user_id,event_id,registration_date) VALUES
(1,1,'2025-05-01'),
(2,1,'2025-05-02'),
(3,2,'2025-04-30'),
(4,2,'2025-04-28'),
(5,3,'2025-06-15');

INSERT INTO Feedback (user_id,event_id,rating,comments,feedback_date) VALUES
(3,2,4,'Great insights!','2025-05-16'),
(4,2,5,'Very informative.','2025-05-16'),
(2,1,3,'Could be better.','2025-06-11');

INSERT INTO Resources (event_id,resource_type,resource_url,uploaded_at) VALUES
(2,'pdf','https://portal.com/resources/tech.pdf','2025-05-01 10:00:00'),
(2,'image','https://portal.com/resources/ai.jpg','2025-04-20 09:00:00'),
(3,'link','https://portal.com/resources/html5','2025-06-25 15:00:00');

-- FIXED QUERIES 

-- 1 Upcoming events per user city
SELECT u.full_name, e.title, e.start_date
FROM Users u
JOIN Registrations r ON u.user_id = r.user_id
JOIN Events e ON r.event_id = e.event_id
WHERE e.status = 'upcoming'
AND u.city = e.city
ORDER BY e.start_date;

-- 2 Top rated events (must have at least 1 feedback for your dataset)
SELECT e.event_id, e.title, AVG(f.rating) AS avg_rating
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.event_id;

-- 3 Inactive users
SELECT *
FROM Users
WHERE user_id NOT IN (
    SELECT user_id FROM Registrations
    WHERE registration_date >= DATE_SUB(CURDATE(), INTERVAL 90 DAY)
);

-- 4 Peak session hours
SELECT event_id, COUNT(*) AS session_count
FROM Sessions
WHERE TIME(start_time) BETWEEN '10:00:00' AND '12:00:00'
GROUP BY event_id;

-- 5 Most active cities 
SELECT u.city, COUNT(DISTINCT r.user_id) AS total_users
FROM Users u
JOIN Registrations r ON u.user_id = r.user_id
GROUP BY u.city
ORDER BY total_users DESC
LIMIT 5;

-- 6 Resource summary
SELECT e.title,
SUM(r.resource_type='pdf') AS pdfs,
SUM(r.resource_type='image') AS images,
SUM(r.resource_type='link') AS links
FROM Events e
LEFT JOIN Resources r ON e.event_id = r.event_id
GROUP BY e.event_id;

-- 7 Low feedback alerts
SELECT u.full_name, e.title, f.rating, f.comments
FROM Feedback f
JOIN Users u ON f.user_id = u.user_id
JOIN Events e ON f.event_id = e.event_id
WHERE f.rating < 3;

-- 8 Sessions per upcoming event
SELECT e.title, COUNT(s.session_id) AS total_sessions
FROM Events e
LEFT JOIN Sessions s ON e.event_id = s.event_id
WHERE e.status = 'upcoming'
GROUP BY e.event_id;

-- 9 Organizer summary
SELECT u.full_name, e.status, COUNT(*) AS event_count
FROM Users u
JOIN Events e ON u.user_id = e.organizer_id
GROUP BY u.full_name, e.status;

-- 10 Feedback gap
SELECT e.*
FROM Events e
LEFT JOIN Feedback f ON e.event_id = f.event_id
WHERE f.feedback_id IS NULL;

-- 11 Daily new user count 
SELECT registration_date, COUNT(*) AS cnt
FROM Users
GROUP BY registration_date;

-- 12 Max sessions event
SELECT event_id, COUNT(*) AS cnt
FROM Sessions
GROUP BY event_id
ORDER BY cnt DESC
LIMIT 1;

-- 13 Avg rating per city
SELECT e.city, AVG(f.rating) AS avg_rating
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.city;

-- 14 Most registered events
SELECT e.title, COUNT(r.registration_id) AS total
FROM Events e
JOIN Registrations r ON e.event_id = r.event_id
GROUP BY e.event_id
ORDER BY total DESC
LIMIT 3;

-- 15 Session conflict 
SELECT s1.*
FROM Sessions s1
JOIN Sessions s2
ON s1.event_id = s2.event_id
AND s1.session_id <> s2.session_id
AND s1.start_time < s2.end_time
AND s1.end_time > s2.start_time;

-- 16 Unregistered active users
SELECT *
FROM Users
WHERE user_id NOT IN (SELECT user_id FROM Registrations);

-- 17 Multi-session speakers
SELECT speaker_name, COUNT(*) AS cnt
FROM Sessions
GROUP BY speaker_name
HAVING cnt > 1;

-- 18 No resources
SELECT e.*
FROM Events e
LEFT JOIN Resources r ON e.event_id = r.event_id
WHERE r.resource_id IS NULL;

-- 19 Completed event summary
SELECT e.title,
COUNT(r.registration_id),
AVG(f.rating)
FROM Events e
LEFT JOIN Registrations r ON e.event_id = r.event_id
LEFT JOIN Feedback f ON e.event_id = f.event_id
WHERE e.status = 'completed'
GROUP BY e.event_id;

-- 20 User engagement
SELECT u.full_name,
COUNT(DISTINCT r.event_id),
COUNT(DISTINCT f.feedback_id)
FROM Users u
LEFT JOIN Registrations r ON u.user_id = r.user_id
LEFT JOIN Feedback f ON u.user_id = f.user_id
GROUP BY u.user_id;

-- 21 Top feedback providers
SELECT user_id, COUNT(*) AS cnt
FROM Feedback
GROUP BY user_id
ORDER BY cnt DESC
LIMIT 5;

-- 22 Duplicate registrations
SELECT user_id, event_id, COUNT(*)
FROM Registrations
GROUP BY user_id, event_id
HAVING COUNT(*) > 1;

-- 23 Registration trend
SELECT DATE_FORMAT(registration_date,'%Y-%m') AS month, COUNT(*)
FROM Registrations
GROUP BY month;

-- 24 Avg session duration
SELECT event_id,
AVG(TIMESTAMPDIFF(MINUTE,start_time,end_time)) AS avg_duration
FROM Sessions
GROUP BY event_id;

-- 25 Events without sessions
SELECT e.*
FROM Events e
LEFT JOIN Sessions s ON e.event_id = s.event_id
WHERE s.session_id IS NULL;