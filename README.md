## Traveling Salesman Problem – Revisited

This project is a **revisit and refactor** of an old academic assignment developed during the *Algorithm Design and Optimization* course.
At the time, the goal was to solve the **Traveling Salesman Problem (TSP)** using **Genetic Algorithms**.

Years later, during a vacation break, I decided to revisit the same problem to answer a simple question:

> *How much have I evolved as a software engineer since then?*

---

## 🎥 Demo

[![TSP Visualization Demo](https://img.youtube.com/vi/nVxjGUpQMfc/hqdefault.jpg)](https://youtu.be/nVxjGUpQMfc)

> Click the image to watch the full demo on YouTube.

---

## 📜 Background

Originally, the project was a playful adaptation of the TSP, humorously called **“Grandma’s Pilgrimage”** (*Romaria da Vovó*).

The first solution focused heavily on:

* Large populations of routes
* Tournament selection
* Elitism
* Mutation strategies
* Worst-swap operations

It worked and produced results — but with **unnecessary complexity**.

---

## 🔁 What Changed This Time

Revisiting the problem made one thing very clear:

> **The simplest solution was also the most effective one.**

### Old approach

* Population composed of **many different routes**
* High algorithmic complexity
* Slower convergence
* Harder to reason about and visualize

### New approach

* Population reduced to **a single route**
* The algorithm iteratively:

    * Swaps cities within the same route
    * Keeps the change only if the total distance improves
* Faster convergence
* More iterations in less time
* Much simpler logic

This is closer to a **hill-climbing / local search strategy**, inspired by genetic algorithms but optimized for clarity and performance.

---

## 📈 Results

* **Old solution distance:** ~40,000 units
* **New solution distance:** ~7,150 units

> Distances are calculated using latitude and longitude differences.
> To approximate kilometers, multiply by ~111.

The improvement was both **algorithmic** and **architectural**.

---

## 🧠 Architecture Improvements

Beyond the algorithm, the project was also restructured to follow **clean architecture principles** and better reflect real-world applications.

Key improvements:

* Clear separation of concerns
* Proper layering
* Dependency injection with Spring Boot
* Decoupling algorithm logic from UI and infrastructure
* Better testability and extensibility

Even though this is a desktop visualization using Swing, the internal structure mirrors what you’d expect in a production backend system.

---

## 🗂 Project Structure

```text
src/main/java
│
├── TravelingSalesmanProblemApplication.java
│
├── algorithm
│   ├── GeneticAlgorithm.java
│   ├── TspSolver.java
│   └── genetic
│       └── Population.java
│
├── application
│   └── AppStart.java
│
├── config
│   └── UiConfig.java
│
├── domain
│   └── model
│       ├── City.java
│       └── Travel.java
│
├── infrastructure
│   └── loader
│       └── CityLoader.java
│
└── ui
    ├── GraphView.java
    └── MainWindow.java
```

---

## 🖥 Visualization

* Implemented using **Swing**
* Real-time visualization of:

    * Cities
    * Current best route
* UI updates are **throttled** to avoid blocking the Event Dispatch Thread (EDT)
* FlatLaf is used for a modern look and feel

---

## ▶ How to Run

### Requirements

* Java 21+ (tested with Java 25)
* Maven

### Run

```bash
mvn spring-boot:run
```

The application will:

1. Load city coordinates from `resources/data/cities.txt`
2. Run the solver
3. Display the evolving route in a Swing window

---

## 💭 Final Thoughts

Reworking this project was more than just a technical exercise.

It made clear that:

* **Complexity is not sophistication**
* Strong fundamentals outlast any specific stack
* Java + Spring and .NET ecosystems are far more similar than they seem
* Good architecture matters just as much as good algorithms

Seeing the contrast between the old and new solutions was incredibly satisfying — and a solid reminder that **real growth happens over time**.