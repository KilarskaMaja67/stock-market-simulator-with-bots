# Stock Market Simulator

A desktop stock market simulation app built with Java. It lets you create companies, track stock prices in real-time, and deploy automated trading bots that use different strategies to buy and sell.

![Application Preview](assets/screenshot.png)

---

## Features

* **Dynamic Markets:** Stock prices change daily using a random walk formula (shifting between -5% and +5%).
* **Live Charts:** Uses **JFreeChart** to show real-time graphs of a single company or multiple companies over time.
* **Automated Trading Bots:** Run bots that trade on their own using three different strategies:
    * *Moving Average Bot:* Buys when the price crosses a historical moving average.
    * *Panic Bot:* Sells immediately if a stock price drops too fast.
    * *Reaction Bot:* Looks at market momentum to figure out if a stock is overbought or oversold.
* **On-the-Fly Adjustments:** Change bot settings and tracking windows directly from the UI while the simulation is running.

---

## How It's Built

The project focuses on clean, decoupled code using two main design patterns:

### 1. Observer Pattern
Connects the stock market data to the bots. When a company's stock price changes, it automatically alerts all registered bots. This makes it easy to add more bots or UI elements without breaking the core logic.

### 2. Strategy Pattern
Keeps the trading algorithms separate from the bots themselves. Because the logic is modular, you can swap a bot's trading personality (like switching from a Panic strategy to a Moving Average strategy) right from the UI without restarting.

---

## Tech Stack

* **Language:** Java (JDK 11+)
* **UI Framework:** Java Swing / AWT
* **Charts:** JFreeChart
* **Testing:** Custom internal test suite (`Tests.java`)
