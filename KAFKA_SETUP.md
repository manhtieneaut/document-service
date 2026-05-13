# Kafka quick setup

## 1) Start Kafka server (after Docker is installed)

```powershell
docker compose -f docker-compose.kafka.yml up -d
```

## 2) Run app with real Kafka mode

```powershell
$env:JAVA_HOME='C:\Users\tiennm1\.jdks\ms-21.0.7'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat bootRun --args='--spring.profiles.active=kafka'
```

## 3) Test publish API

```powershell
$body = @{ key='k1'; message='hello kafka' } | ConvertTo-Json
Invoke-RestMethod -Uri 'http://localhost:8081/api/kafka/publish' -Method Post -ContentType 'application/json' -Body $body
```

## 4) Stop Kafka server

```powershell
docker compose -f docker-compose.kafka.yml down
```

## Notes

- Default mode is mock mode (no Kafka required): `app.kafka.mock-enabled=true` in `application.properties`.
- Real Kafka mode is enabled by profile `kafka` in `application-kafka.properties`.
