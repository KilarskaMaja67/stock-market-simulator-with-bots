# stock-market-simulator-with-bots
A desktop-based stock market simulation platform built in Java. This application allows users to dynamically add companies, track historical market data, visualize price fluctuations in real-time, and deploy automated trading bots with customizable algorithmic strategies.

![Application Preview](assets/screenshot.png)

## Key Features

* **Dynamic Market Generation:** Simulates daily stock price fluctuations using stochastic walk logic (between -5% and +5% adjustments).
* **Real-Time Data Visualization:** Utilizes **JFreeChart** to render multi-series line graphs tracking single or combined company histories across simulated timelines.
* **Algorithmic Trading Bots:** Deploys automated trading bots executing custom strategies:
    * *Moving Average Bot:* Identifies buy signals when current prices cross historic moving averages.
    * *Panic Bot:* Triggers rapid sell orders upon detecting sudden asset drops.
    * *Reaction Bot:* Evaluates overbought or oversold conditions based on multi-day market momentum.
* **Live Parameter Tuning:** Dynamically adjust bot sensitivity thresholds and observation windows directly through the GUI without restarting the simulation.

---

## Architecture & Design Patterns

This project was built with clean code practices and explicit decoupled object communication in mind.

### 1. The Observer Pattern
Used to decouple the stock market data from the entities reacting to it. 
* `Company` acts as the **Subject**.
* `Bot` implements the `Observer` interface. 
* *Why it matters:* When a new market day is generated, the company automatically notifies all subscribed bots. This allows us to scale up to dozens of concurrent bots or tracking UIs without modifying the core `Company` logic.

### 2. The Strategy Pattern
Used to make the bots' trading algorithms interchangeable at runtime.
* The `Bot` holds a reference to a `Strategy` interface.
* Specific logic is isolated in classes like `MovingAverageStrategy` or `PanicStrategy`.
* *Why it matters:* This isolates algorithmic mathematical logic from execution logic, enabling hot-swappable bot personalities via the "Update Bots" UI controls.

---

## Tech Stack & Dependencies

* **Language:** Java (JDK 11+)
* **GUI Framework:** Java Swing / AWT
* **Charting Library:** JFreeChart
* **Testing Framework:** Built-in custom unit testing suite (`Tests.java`)

---
