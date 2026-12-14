# Student Management System

A Java and Maven project that uses Hibernate and PostgreSQL.

## Requirements

- JDK 21
- Maven
- PostgreSQL

## Database configuration

Create a PostgreSQL database named `student_management_db`. The default connection URL and username are configured in `src/main/resources/META-INF/persistence.xml`.

Set the `DB_PASSWORD` environment variable to the password for your PostgreSQL user before running the application. For example, in PowerShell:

```powershell
$env:DB_PASSWORD = "your-database-password"
```

## Build

```powershell
mvn clean package
```
