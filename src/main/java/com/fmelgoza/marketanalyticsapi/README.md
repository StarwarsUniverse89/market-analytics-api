# Ticket Management API

A production-style Spring Boot REST API for managing tickets, 
featuring layered architecture, PostgreSQL integration, validation, 
global exception handling, and Docker containerization.

## Features
- Create, read, update, delete tickets
- Input validation
- Global error handling
- H2 in-memory database
- Layered architecture (Controller, Service, Repository)

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database

## Endpoints

### Get all tickets
# Market Analytics API

A Spring Boot REST API for tracking tickers, storing price history, and calculating market analytics such as SMA, volatility, RSI, and summary metrics.

## Features
- Manage tracked tickers
- Store historical price data
- Calculate Simple Moving Average (SMA)
- Calculate Volatility
- Calculate Relative Strength Index (RSI)
- Return combined analytics summary
- Validation and global exception handling
- PostgreSQL persistence

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Endpoints

### Tickers
- GET /tickers
- GET /tickers/{symbol}
- POST /tickers
- DELETE /tickers/{symbol}

### Prices
- POST /prices
- GET /prices/{symbol}

### Analytics
- GET /analytics/{symbol}/sma?period=3
- GET /analytics/{symbol}/volatility?period=3
- GET /analytics/{symbol}/rsi?period=3
- GET /analytics/{symbol}/summary?period=3

## Example Summary Response

```json
{
  "symbol": "NVDA",
  "period": 3,
  "sma": 113.43,
  "volatility": 0.012032,
  "rsi": 84.62
}