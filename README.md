# Pokedex Search Engine

A full-stack Pokedex application with a PostgreSQL caching layer.

## Tech Stack
- **Backend:** Java (Spring Boot) via Eclipse IDE
- **Frontend:** React JS via VS Code
- **Database:** PostgreSQL

## Setup Instructions

### 1. Database Setup
Run the following query in your PostgreSQL database:
```sql
CREATE TABLE pokemon_cache (
    name VARCHAR(100) PRIMARY KEY,
    api_data TEXT NOT NULL,
    cached_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
