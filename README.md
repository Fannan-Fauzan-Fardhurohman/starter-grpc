# gRPC Bootcamp - Spring Boot gRPC Starter

A Spring Boot application demonstrating gRPC (Google Remote Procedure Call) implementation with security features including JWT authentication and MySQL database integration.

## 📋 Overview

This project is a demo application showcasing how to integrate gRPC with Spring Boot, providing a foundation for building high-performance, language-agnostic microservices using Protocol Buffers for service definitions. 

## 🛠️ Tech Stack

- **Java**:  17
- **Spring Boot**:  4.0.1
- **gRPC**: 1.69.0
- **Protocol Buffers**: 3.25.1
- **Database**: MySQL
- **Security**: Spring Security with JWT
- **Build Tool**: Maven

## 🚀 Features

- ✅ gRPC server implementation with Spring Boot
- ✅ Protocol Buffers for service definitions
- ✅ JWT-based authentication
- ✅ Spring Security integration
- ✅ MySQL database connectivity with Spring Data JPA
- ✅ REST API support (Spring Web)
- ✅ Automated protobuf compilation

## 📦 Dependencies

### Core Dependencies
- `spring-boot-starter` - Core Spring Boot functionality
- `spring-boot-starter-web` - REST API support
- `spring-boot-starter-data-jpa` - Database access layer
- `spring-boot-starter-security` - Security features

### gRPC Dependencies
- `grpc-server-spring-boot-starter` (3.1.0.RELEASE) - gRPC server integration
- `grpc-stub` - gRPC stub generation
- `grpc-protobuf` - Protocol Buffers support

### Security Dependencies
- `jjwt-api`, `jjwt-impl`, `jjwt-jackson` (0.11.5) - JWT token handling

### Database
- `mysql-connector-j` - MySQL database driver

## 🏃 Getting Started

### Prerequisites
- Java 17 or higher
- MySQL database server
- Maven (or use the included Maven wrapper)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Fannan-Fauzan-Fardhurohman/starter-grpc.git
   cd starter-grpc
