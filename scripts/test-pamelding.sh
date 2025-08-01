#!/bin/bash

# Get SYSTEM token for amt-deltaker-bff
TOKEN=$(./get-system-token.sh amt-deltaker-bff --token-only)

curl -X POST http://localhost:8085/kafka/mulighetsrommet/deltakerliste \
  -H "Content-Type: application/json" \
  -d '{
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "tiltakskode": "ARBEIDSFORBEREDENDE_TRENING"
  }' \
  -w "\nCreate deltakerliste status: %{http_code}\n"

sleep 1

# Test the pamelding endpoint
curl -X POST http://localhost:8090/pamelding \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "deltakerlisteId": "123e4567-e89b-12d3-a456-426614174000",
    "personident": "12345678901"
  }' \
  -w "\nPamelding status: %{http_code}\n"
