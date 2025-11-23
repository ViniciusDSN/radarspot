# Radarspot Backend

## Description
This is a backend service for a cryptocurrency portfolio management application. It allows users to manage their wallets and track cryptocurrency holdings. It includes features for snapshotting data and integrating with external APIs for real-time pricing.

## Technologies
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- SQLite
- Maven

## Setup
1. Clone the repository.
2. Ensure you have Java 17 installed.
3. Configure the `.env` file (or `application.properties`) if needed.
4. Run the application:
   ```sh
   ./mvnw spring-boot:run
   ```

## API Endpoints

### Users
- `POST /users` - Create a new user
- `GET /users/{id}` - Get a user by ID
- `GET /users` - List all users (supports pagination)
- `PUT /users/{id}` - Update a user
- `DELETE /users/{id}` - Delete a user

### Wallets
- `POST /wallets` - Create a new wallet
- `GET /wallets/{id}` - Get a wallet by ID
- `GET /wallets` - List all wallets
- `PUT /wallets/{id}` - Update a wallet
- `DELETE /wallets/{id}` - Delete a wallet

### Cryptocurrencies
- `POST /cryptocurrencies` - Add a cryptocurrency to a wallet
- `GET /cryptocurrencies/{id}` - Get a cryptocurrency
- `GET /cryptocurrencies` - List all cryptocurrencies
- `PUT /cryptocurrencies/{id}` - Update a cryptocurrency
- `DELETE /cryptocurrencies/{id}` - Remove a cryptocurrency
- `POST /cryptocurrencies/{id}/snapshot` - Create a snapshot
- `GET /cryptocurrencies/{id}/snapshots` - List snapshots for a cryptocurrency
- `POST /cryptocurrencies/restore?snapshotId={id}` - Restore from a snapshot

### External API
- `GET /api/external/prices?ids={ids}&vsCurrencies={currency}` - Get current crypto prices from CoinGecko

## Database
The project uses SQLite. The database file `radarspot.db` will be created in the project root.

## Snapshots
Snapshots allow you to save the state of a cryptocurrency holding at a specific point in time and restore it later if needed.
