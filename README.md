# Microservices Mini

This is a small Spring Boot project with 3 services and RabbitMQ.

I made this mainly to practice event-driven architecture and see how services can talk through RabbitMQ instead of calling each other directly.

## Services

- `order-service` - takes the order request and sends an event
- `stock-service` - listens for order events
- `email-service` - listens for order events too

## Ports

- `order-service` - `8080`
- `stock-service` - `8081`
- `email-service` - `8082`

## Flow

```text
Client
  |
  v
order-service
  |
  v
RabbitMQ exchange
  |----------------------|
  v                      v
stock queue          email queue
  |                      |
  v                      v
stock-service      email-service
```

## What you need

- Java 17
- Maven
- RabbitMQ running locally

## Run without Docker

Start each service from its own folder:

```bash
./mvnw spring-boot:run
```

I usually start them in this order:

1. RabbitMQ
2. `order-service`
3. `stock-service`
4. `email-service`

## Docker

If you have Docker installed, you can start everything from the root folder with:

```bash
docker compose up --build
```

RabbitMQ UI:

- `http://localhost:15672`
- username: `guest`
- password: `guest`


## Folder layout

```text
microservices-mini/
├── README.md
├── .gitignore
├── docker-compose.yml
├── email-service/
├── order-service/
└── stock-service/
```

