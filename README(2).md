# Parkwise — Smart Parking Management System

A full-stack Java web application built with Java 17, Spring Boot, Thymeleaf and an H2 database.

## Run locally
1. Install **JDK 17** and **Maven 3.8+**.
2. Extract this ZIP and open a terminal in the `Smart-Parking-Management-System` folder.
3. Run: `mvn spring-boot:run`
4. Open `http://localhost:8080`.

The first launch automatically seeds 46 slots across two floors:
- 16 two-wheeler slots (B1–B8 on each floor)
- 24 four-wheeler slots (C1–C12 on each floor)
- 6 heavy-vehicle slots (H1–H3 on each floor)

Database files are stored in `./data/parkingdb`. Use the H2 console at `/h2-console` (JDBC URL `jdbc:h2:file:./data/parkingdb`, user `sa`, blank password).

## Implemented features
- Parking facility/floor/slot/category/status management; add slots through the UI.
- Vehicle registration, owner and type; `Vehicle` base class with `TwoWheeler`, `FourWheeler`, `HeavyVehicle` subclasses.
- Automatic category-matched allocation and unique ticket generation.
- Entry/exit timestamps, history, live availability map and slot release.
- Hourly billing: ₹20 two-wheeler, ₹40 four-wheeler, ₹80 heavy vehicle; each started hour is billed.
- Capacity-full and invalid allocated-slot exceptions; duplicate active registration protection.
- `SlotStatus` enum (`AVAILABLE`, `OCCUPIED`, `OUT_OF_SERVICE`).
- Generic history contract `RecordStore<T>`.
- `ParkingOperations` interface.
- `synchronized` check-in/check-out methods plus transactional database writes to prevent two concurrent check-ins from taking the same available slot.

## Java concepts mapping
| Requirement | Implementation |
|---|---|
| Inheritance | `Vehicle` → `TwoWheeler`, `FourWheeler`, `HeavyVehicle` |
| Enumerations | `SlotStatus`, `VehicleType` |
| Generics | `RecordStore<T>` |
| Interface | `ParkingOperations` |
| Custom exceptions | `ParkingCapacityException`, `InvalidSlotException` |
| Multithreading safety | synchronized allocation and exit methods |
| Persistence | Spring Data JPA + file-backed H2 |

## Notes
This is a local/demo deployment configuration. For a public production deployment, use PostgreSQL, authentication/authorization, HTTPS, audit logging and database-level locking/unique constraints. The initial slot map renders floors 1 and 2; newly added slots are persisted and shown in the slot inventory.

## Deploy on Render
1. Push this repository to GitHub.
2. In Render, choose **New → Blueprint** and connect the GitHub repository.
3. Render detects `render.yaml`, builds the Docker image and deploys the service.
4. Open the generated `https://...onrender.com` URL.

The included Dockerfile builds the Maven application with Java 17. Note: the default H2 file database is suitable for demos; on ephemeral/free hosting, local files may be reset on redeploy/restart. Use a managed PostgreSQL database for durable production data.
