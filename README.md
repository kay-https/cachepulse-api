# CachePulse API ☕⚡

A simple Spring Boot API demonstrating how caching can improve backend performance.

## Concept

When a request is processed for the first time, the API simulates a slow external service.

The response is then stored in memory so future requests return instantly.

## Example

First request:

GET /weather?city=rio

Response time: ~3 seconds

Second request:

GET /weather?city=rio

Response time: ~5ms (served from cache)

## Features

- simple in-memory cache using HashMap
- simulation of slow external service
- cache hit and miss logging
- simple REST endpoint
- clean and didactic architecture

## Tech Stack

- Java
- Spring Boot
- Maven

## Endpoint

GET /weather?city={city}

Example:

/weather?city=rio

## Purpose

This project is part of the **#30DaysOfJavaWithKay challenge**, where I build small backend experiments to explore real-world backend concepts.
