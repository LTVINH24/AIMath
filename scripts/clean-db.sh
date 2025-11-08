#!/bin/bash

# Check for application.properties
if [ ! -f src/main/resources/application.properties ]; then
  echo "application.properties not found!"
  exit 1
fi

# Read variables from application.properties
DB_URL=$(grep '^spring.datasource.url=' src/main/resources/application.properties | cut -d'=' -f2)
DB_USERNAME=$(grep '^spring.datasource.username=' src/main/resources/application.properties | cut -d'=' -f2)
DB_PASSWORD=$(grep '^spring.datasource.password=' src/main/resources/application.properties | cut -d'=' -f2)

# Clean database using Flyway
./mvnw flyway:clean \
  -Dflyway.cleanDisabled=false \
  -Dflyway.url="$DB_URL" \
  -Dflyway.user="$DB_USERNAME" \
  -Dflyway.password="$DB_PASSWORD"
