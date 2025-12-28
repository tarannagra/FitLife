# FitLife

## Building Locally

Given that my primary operating system for development is Linux, specifically Arch Linux. The following setup process follows what I have done to setup my own development environment. Please consult your operating system's packages to find the suitable packages for you.

### Prerequisites

- Java OpenJDK 21 
- Maven
- Apache Tomcat9
- MariaDB

```bash
$ sudo pacman -Sy jdk21-openjdk maven tomcat9 mariadb
```

### Enabling Apache Tomcat9

Please note that enabling / disabling the service determines whether or not the process runs on boot or not.

```bash
$ sudo systemctl enable tomcat9.service
$ sudo systemctl start tomcat9.service
```

> [!WARNING]
>
> Be sure to turn it off when not using it, since it **does** eat up ~400MB of RAM.

```bash
$ sudo systemctl stop tomcat9.service
$ sudo systemctl disable tomcat9.service
```

### Initialising MariaDB

Follow through the installation program. You should enable / disable what you need.

> [!NOTE]
> The default root password would be **nothing** if this is the first installation. Hit enter to continue. 

```bash
$ sudo mariadb-secure-installation
```

You should **ideally**:
- Remove anonymous users.
- Disable remote root login.
- Remove test databases.

And then, follow into creating the database in MariaDB:

```bash
$ sudo mariadb
```

Place the following schema into the MariaDB interactive window:

```mysql
CREATE DATABASE fitlife;

CREATE USER 'fitlife'@'localhost' IDENTIFIED BY 'fitlifeAdmin';

GRANT ALL PRIVILEGES ON fitlife.* TO 'fitlife'@'localhost';

FLUSH PRIVILEGES;

USE fitlife; 

CREATE TABLE users (
    userID INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);

INSERT INTO users (username, email, password) VALUES ('nagrat', 'nagrat@fitlife.com', 'fitLifeIsTheBest2025!');
```

Or alternatively, copy this schema into a file, and then run:

```bash
$ sudo mariadb -u 'fitlife' -p fitlife < schema.sql 
```

## Building the WAR File

By cloning the repository:

```bash
$ git clone https://github.coventry.ac.uk/7051CEM-2425/nagrat-2526-sem1
```

Change into the directory, and compile with Maven:

```bash
$ cd nagrat-2526-sem1
$ mvn clean package
```

In `target/`, you **should** find the finalised `fitlife.war` file. With Apache Tomcat9 running, navigate to <http://localhost:8080> 
