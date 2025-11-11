# 🪙 Bitcoin Analyser API

A **Spring Boot** project that provides a RESTful API to fetch the **real-time Bitcoin price** from the Binance public API.  
This application is designed to demonstrate clean architecture, external API consumption, and REST best practices — a perfect portfolio-ready backend project.

---

## ✨ Core Features

* **Real-Time Bitcoin Price:** Fetches the current BTC price in USD using the Binance API.
* **Clean Architecture:** Organized into layers (Controller → Service → Model) for maintainability.
* **RESTful Endpoint:** Simple, lightweight JSON endpoint for easy integration with any frontend or script.
* **Timestamped Data:** Each response includes a precise UTC timestamp.
* **Production-Ready Foundation:** Built to easily extend with caching (Redis), database storage, or WebSocket streaming.

---

<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/610858d4-3a1e-4f3a-b964-115bcf9d4a6f" />

## 🛠️ Tech Stack & Dependencies

This project is built with **Java 17** and **Spring Boot 3.3.x**.  
Main dependencies include:

* **Spring Boot:**
  * `spring-boot-starter-web`: For building RESTful APIs.
  * `spring-boot-starter-actuator`: For monitoring and health checks.
  * `spring-boot-devtools`: For hot reloading during development.
* **Utilities:**
  * `lombok`: Reduces boilerplate with annotations like `@Data`, `@AllArgsConstructor`, and `@NoArgsConstructor`.
  * `jackson-databind`: For JSON serialization (included by default).
* **Testing:**
  * `spring-boot-starter-test`: Provides JUnit and MockMvc for unit/integration testing.

---

