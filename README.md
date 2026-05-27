# day6minibugtracker

Setup instructions:

1. Create the database and table using the provided SQL:

```
mysql -u root -p < src/main/resources/db/schema.sql
```

2. Set environment variables before running the app (replace values):

PowerShell:

```
$env:DB_URL = "jdbc:mysql://localhost:3306/bugtracker?useSSL=false&allowPublicKeyRetrieval=true"
$env:DB_USER = "root"
$env:DB_PASSWORD = "your_password"
```

Command Prompt:

```
set DB_URL=jdbc:mysql://localhost:3306/bugtracker?useSSL=false&allowPublicKeyRetrieval=true
set DB_USER=root
set DB_PASSWORD=your_password
```

3. Build and run:

```
mvn clean compile
mvn exec:java
```

If you don't want to connect to a database, the app can still be used for in-memory tasks/bugs via the menu (they won't persist).
