# Campus Library Java App

Simple modular Java backend for a campus library.

## Project layout
```
src/com/university/library/
  model/Book.java
  model/Member.java
  service/LoanPolicy.java
  service/DefaultLoanPolicy.java
  service/LibraryService.java
  util/AppLogger.java
  util/DBHelper.java
  app/Main.java
  app/LibrarySearchFrame.java
```

## Compile (from project root)
```bash
javac -d out src/com/university/library/**/*.java
```

## Run
```bash
java -cp out com.university.library.app.Main
# To run the Swing demo:
java -cp out com.university.library.app.LibrarySearchFrame
```

## Notes
- `Member.setMaxLoans` enforces 1..10.
- `DBHelper` requires JDBC driver (e.g. mysql-connector) on classpath and a `librarydb` database.
