#!/bin/bash

OAUTH_SERVER="${OAUTH_SERVER:-http://localhost:8081}"
CLIENT_ID="amt-deltaker-bff-client-id"
CLIENT_SECRET="${CLIENT_SECRET:-mock-client-secret}"
AUDIENCE="${AUDIENCE:-default}"

RESPONSE=$(curl -s -X POST "$OAUTH_SERVER/default/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=client_credentials" \
  -d "client_id=$CLIENT_ID" \
  -d "client_secret=$CLIENT_SECRET" \
  -d "scope=api://amt-deltaker/.default" \
  -d "audience=$AUDIENCE")

TOKEN=$(echo "$RESPONSE" | jq -r '.access_token // empty')

if [ -z "$TOKEN" ]; then
  echo "Error: Could not extract access_token from response:" >&2
  echo "$RESPONSE" >&2
  exit 1
fi

echo "$TOKEN"
