# MariaDB

## Connecting to MariaDB with the CLI and Superuser Rights

```bash
$ sudo mariadb -A fitlife
```

## Create Database

```mysql
CREATE DATABASE fitlife;
```

### Create User Account for Database

Username: fitlife

Password: fitlifeAdm!n

```mysql
CREATE USER 'fitlife'@'localhost' IDENTIFIED BY 'fitlifeAdm!n';
GRANT ALL PRIVILEGES ON fitlife.* TO 'fitlife'@'localhost';
FLUSH PRIVILEGES;
USE fitlife; 
```

### Create User Table

```mysql

CREATE TABLE users (
    userID INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Inserting dummy data
INSERT INTO users (username, email, password) VALUES ('nagrat', 'nagrat@fitlife.com', 'fitLifeIsTheBest2025!');
```

### Create Workout Table

```mysql
CREATE TABLE workouts (
    workoutID INT AUTO_INCREMENT PRIMARY KEY,
    userID INT NOT NULL,
    workoutName VARCHAR(255) NOT NULL,
    workoutType VARCHAR(255) NOT NULL,
    duration DECIMAL(5, 2) NOT NULL,
    calories INT NOT NULL,
    workoutDate DATETIME NOT NULL,
    notes TEXT NULL,
    CONSTRAINT fk_user
        FOREIGN KEY (userID)
        REFERENCES users(userID)
        ON DELETE CASCADE
);

-- Inserting dummy data again
INSERT INTO workouts (userID, workoutName, workoutType, duration, calories, workoutDate, notes ) 
VALUES ( 1, 'Morning Jog', 'Cardio', '35.5', '300', '2025-01-15 07:30:00', 'Nice weather, burned good calories.');
```

## Match userID to Workout

```mysql
SELECT u.username, w.workoutName FROM workouts w JOIN users u ON w.userID = u.userID;
```

## Alter and Add Distance

```mysql
ALTER TABLE workouts ADD COLUMN distance double DEFAULT 0;
```
