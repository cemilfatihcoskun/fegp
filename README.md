# FEGP
Fatih's E-Governance Project

# Installation

## Database Installation
The project uses PostgreSQL19.

To create the relevant user and database without dockerized environments:
sudo psql -U postgres -h 127.0.0.1 -p 5432 -f database/init.sql

## Intellj .env Configuration
Set .env file in
Run > Edit Configurations > Application > FegpApplication => Environment variables

## Admin panel

See the [frontend setup and API console guide](docs/frontend/spec.md).
