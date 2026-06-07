# JavaDocs Guide

Generate JavaDocs from the project root:

```powershell
$files = Get-ChildItem -Recurse src\main\java\com\airtribe -Filter *.java | ForEach-Object FullName
javadoc -d docs\javadoc $files
```

Important API areas:

- `entity.MedicalEntity` is the abstract base class for common ID and creation-time behavior.
- `entity.Person` demonstrates inheritance and constructor chaining for `Doctor` and `Patient`.
- `entity.Bill` and `entity.SeniorCitizenBill` demonstrate overridden billing behavior through dynamic dispatch.
- `service.PatientService`, `DoctorService`, and `AppointmentService` implement CRUD, search, streams, synchronization, and observer notification.
- `util.DataStore<T>` demonstrates generics, iterators, synchronized storage, and collection usage.
- `util.CSVUtil` and `util.SerializationUtil` demonstrate try-with-resources persistence.

Java package note: the assignment requested an `interface` package, but `interface` is a Java keyword. This project uses `interfaces` for `Searchable` and `Payable`.
