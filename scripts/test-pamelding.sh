#!/bin/bash

# Get SYSTEM token for amt-deltaker-bff
TOKEN=$(./get-system-token.sh amt-deltaker-bff --token-only)

# Test the pamelding endpoint
curl -X POST http://localhost:8090/pamelding \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "deltakerlisteId": "123e4567-e89b-12d3-a456-426614174000",
    "personident": "12345678901"
  }' \
  -w "\nHTTP Status: %{http_code}\n"
