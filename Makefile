default: build

.PHONY: clean build dump model

clean:
	@mvn clean

build:
	@mvn package 

dump:
	@echo "Enter MariaDB (not sudo) password when prompted"
	@mariadb-dump -u fitlife -p fitlife > fitlife_dump.sql

model:
	@mvn compile
	@mvn exec:java -Dexec.mainClass="com.nagrat.ml.ModelTrainer" -q
