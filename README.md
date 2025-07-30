# AMT E2E Testing

A POC for local end-to-end testing of the AMT ecosystems.
Currently only supports amt-deltaker, but can be extended to include other services in the future.
A testrunner and more comprehensive test suite will need to be added later, as well as better mocking of external dependencies and orchestration of the test environment.

## Overview

This project sets up a complete local testing environment that includes:

- **amt-deltaker**: The main AMT participant service
- **PostgreSQL**: Database with pre-configured schemas for all services
- **Apache Kafka**: Message broker for event-driven communication
- **Unleash**: Feature flag management
- **Mock OAuth2 Server**: Authentication and authorization testing
- **Mock Services**: Simulated external dependencies

## Prerequisites

- Docker and Docker Compose
- Bash shell (for scripts)
- `jq` (recommended for token extraction)

## Quick Start

1. **Clone and setup**:
   ```bash
   git clone <repository-url>
   cd amt-e2e-testing
   ```

2. **Start the environment**:
   ```bash
   docker-compose up -d
   ```

3. **Wait for services to be healthy**:
   ```bash
   docker-compose ps
   ```

4. **Test the setup**:
   ```bash
   ./scripts/test-pamelding.sh
   ```

## Architecture

### Services

| Service | Port | Description |
|---------|------|-------------|
| amt-deltaker | 8090 | Main participant management service |
| postgres | 5432 | PostgreSQL database with logical replication |
| kafka | 9092 | Apache Kafka message broker |
| unleash | 4242 | Feature flag management |
| mock-oauth2-server | 8081 | OAuth2 authentication mock |
| mocks | 8085 | External service mocks |

### Mock Services

The mock service provides simulated responses for:

- **amt-person-service**: NAV employee and organizational unit data
- **amt-arrangor**: Training provider information
- **poao-tilgang**: Access control decisions
- **isoppfolgingstilfelle**: Follow-up case status

## Configuration

### Environment Variables

Create a `.env` file to customize the setup:

```bash
# Branch Configuration
BRANCH_DELTAKER=main

# Development Configuration
DEBUG_MODE=false
DEVELOPMENT_MODE=true
NAIS_CLUSTER_NAME=local
```

### Available Branches

You can test different branches of amt-deltaker by setting:
```bash
BRANCH_DELTAKER=feature/your-branch-name
```

## Scripts

### `./scripts/get-system-token.sh`

Generates JWT tokens for system-to-system authentication:

```bash
# Get token for amt-deltaker-bff (outputs token only)
./scripts/get-system-token.sh
```

The script is pre-configured to generate tokens for amt-deltaker-bff and outputs only the access token for use in other scripts.

### `./scripts/test-pamelding.sh`

Tests the pamelding (enrollment) endpoint:

```bash
./scripts/test-pamelding.sh
```

This script:
1. Obtains a system token
2. Calls the pamelding endpoint with test data
3. Displays the HTTP response

## Database

PostgreSQL is configured with:
- **Logical replication** enabled for Change Data Capture
- **Multiple databases** for different services
- **Superuser privileges** for development convenience

### Database Setup

The `infrastructure/postgres/init/01-create-databases.sql` script creates:
- `unleash_db` for feature flags
- `amt_deltaker_db` for participant data
- Users with appropriate permissions

## Authentication

The mock OAuth2 server provides JWT tokens with:
- **Client credentials flow** for system authentication
- **Configurable claims** for different client types
- **Local issuer** for development

### Supported Clients

- `amt-deltaker-bff-client-id`
- `amt-distribusjon-client-id`
- `amt-tiltaksarrangor-bff-client-id`

## Development Workflow

1. **Start the environment**:
   ```bash
   docker-compose up -d
   ```

2. **Make changes to amt-deltaker** (if needed):
   - Update `BRANCH_DELTAKER` in `.env`
   - Rebuild: `docker-compose up --build amt-deltaker`

3. **Run tests**:
   ```bash
   ./scripts/test-pamelding.sh
   ```

4. **View logs**:
   ```bash
   docker-compose logs -f amt-deltaker
   ```

5. **Clean up**:
   ```bash
   docker-compose down -v  # Removes volumes
   ```

## Troubleshooting

### Services won't start

1. Check if ports are available:
   ```bash
   lsof -i :5432,8090,9092,4242,8081,8085
   ```

2. View service logs:
   ```bash
   docker-compose logs <service-name>
   ```

3. Restart individual services:
   ```bash
   docker-compose restart <service-name>
   ```

### Database connection issues

1. Verify PostgreSQL is healthy:
   ```bash
   docker-compose ps postgres
   ```

2. Test database connection:
   ```bash
   docker-compose exec postgres psql -U postgres -l
   ```

### Token generation fails

1. Check mock OAuth2 server:
   ```bash
   docker-compose logs mock-oauth2-server
   ```

2. Verify server is responding:
   ```bash
   curl http://localhost:8081/default/jwks
   ```
