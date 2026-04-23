# api-csv
 - REST API that reads from CSV-file and converts to JSON format.

## Getting started

## Building the application 
- Clone repository using the terminal:
git clone https://github.com/TennyOne/api-csv.git

- Navigate into api-csv folder using terminal and, run:
mvn clean package

## Running the application
- While inside the api-csv folder using the terminal run:
java -jar target\api-csv-0.0.1-SNAPSHOT.jar

The api runs on your localhost:
http://localhost:8080

## CSV setup 
- no header row, columns are in a fixed order(see below) and separated using ";".
- CSV-order:
id | name | age | email

- example:
1;adam;35;mail@email.com

- CSV file location:
api-csv\src\main\resources\data.csv

## Endpoint
- GET | /api/data | Returns all rows
- GET | /api/data?limit=5 | Returns 5 row

- example request:
http://localhost:8080/api/data?limit=1

- example response:
    {
        "id": "1",
        "name": "Alice",
        "age": "28",
        "email": "alice@example.com"
    }


### Prerequisites
- Java 21 or higher
- Maven
- Git