# Finance Forge

**A gamified personal finance application built with Java and JavaFX.**

Finance Forge makes personal finance more engaging by combining financial tracking tools with game-inspired progression. Users can manage their accounts, record transactions, monitor budgets, visualize spending, and complete quests as they build better financial habits.

## Overview

Managing personal finances can feel repetitive, especially when starting to build budgeting and saving habits. Finance Forge approaches this problem by incorporating gamification into a personal finance application.

The application brings together core financial management features and a quest-based progression system, allowing users to interact with their finances while working toward goals.

## Features

- **Financial Dashboard:** View account information and financial activity in one place.
- **Transaction Tracking:** Record income and expenses with transaction categories and dates.
- **Spending Visualization:** Explore transaction breakdowns through an interactive pie chart.
- **Account Management:** Track account balances and financial activity.
- **Budget Management:** Create and monitor budgets.
- **Quest System:** Progress through 10 financial quests designed to make personal finance more interactive.
- **Gamified Experience:** Combine financial management with game-inspired progression and an interactive interface.
  
## Screenshots

### Dashboard
![Finance Forge Dashboard](assets/screenshots/dashboard.webp)

### Transaction Logging
![Transaction Logging](assets/screenshots/transaction-logging.webp)

### Quest System
![Quest System](assets/screenshots/quest-system.webp)

### Budgeting Quiz
![Budgeting Quiz](assets/screenshots/budgeting-quiz.webp)

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Core application logic |
| JavaFX | Graphical user interface |
| Maven | Dependency management and build automation |
| JavaFX Charts | Financial data visualization |

## Project Structure

```text
finance-forge/
├── pom.xml
├── .gitignore
└── src/
    └── main/
        └── java/
            └── com/
                └── example/
                    ├── Main.java
                    ├── MenuView.java
                    ├── GameMenuView.java
                    ├── GameSceneManager.java
                    ├── BankAccount.java
                    ├── Budget.java
                    ├── LogStatement.java
                    ├── LogView.java
                    ├── Quest.java
                    ├── QuestView.java
                    └── TableData.java
```

## Getting Started

### Prerequisites

- Java JDK 17
- Apache Maven

### Installation

1. Clone the repository:

```bash
git clone https://github.com/rinavlabs/finance-forge.git
```

2. Navigate to the project directory:

```bash
cd finance-forge
```

3. Run the application:

```bash
mvn clean javafx:run
```

Maven will resolve the required dependencies and launch the JavaFX application.

## What I Learned

Developing Finance Forge provided experience with:

- Building desktop applications using Java and JavaFX.
- Organizing application logic across multiple classes.
- Managing financial data, transactions, and budgets.
- Connecting data models with graphical interface components.
- Using charts to communicate financial information.
- Implementing game-inspired progression mechanics in a practical application.

## Future Improvements

- Persistent storage for accounts, budgets, and transactions.
- More detailed spending analytics and financial reports.
- Additional customization for budgets and financial goals.
- Expanded quest and achievement systems.

---

*Finance Forge is a personal finance application developed as a Java project.*
