<div align="center">

# BridgeLabz CG Training — Java Programming

**Scenario-Based Problem Solving | Core Java | Programming Fundamentals**

![Java](https://img.shields.io/badge/Java-Programming-ED8B00?logo=openjdk&logoColor=white)
![Problems](https://img.shields.io/badge/Problems-09-blue)
![Training Days](https://img.shields.io/badge/Training_Days-03-purple)
![Status](https://img.shields.io/badge/Status-In_Progress-brightgreen)
![GitHub](https://img.shields.io/badge/GitHub-anjha1-181717?logo=github)

</div>

## About the Repository

This repository documents my daily Java programming practice during the BridgeLabz CG Training program. It focuses on translating real-world scenarios into structured Java solutions, strengthening logical thinking, mathematical reasoning, conditional programming and problem-solving skills.

## Training Progress

| Day | Date | Exercises | Source Directory |
|:---:|---|:---:|---|
| 01 | 18 December 2026 | 4 | [Day1](./Day1) |
| 02 | 19 December 2026 | 4 | [Day2](./Day2) |
| 03 | 21 December 2026 | 1 | [Day3](./Day3) |
| **Total** | | **9** | **3 training days** |

## Problem Index

### Day 1 — Mathematical Logic and Conditional Programming

| No. | Problem | Java Solution | Concepts |
|:---:|---|---|---|
| 01 | Annual Personal Income Tax Calculator | [Source](./Day1/taxcalculator.java) | Progressive tax, arithmetic |
| 02 | Freight Cargo Tariff Calculator | [Source](./Day1/cargotariff.java) | Conditional pricing, surcharges |
| 03 | Calendar Next-Day Rollover Calculator | [Source](./Day1/rollovercalculator.java) | Leap years, date boundaries |
| 04 | Clock Angle Calculator | [Source](./Day1/clockangle.java) | Geometry, mathematical expressions |

### Day 2 — Decision Making and Real-World Applications

| No. | Problem | Java Solution | Concepts |
|:---:|---|---|---|
| 05 | Three-Factor Loan Approval Risk Tier Screener | [Source](./Day2/loanapprovalriskscreener.java) | Logical operators, decision priority |
| 06 | Quadratic Roots and Nature Finder | [Source](./Day2/rootnatureandvaluefinder.java) | Discriminant, square roots |
| 07 | Hotel Room Tariff Calculator | [Source](./Day2/hotelroomtariff.java) | Conditional billing, percentages |
| 08 | Warehouse Rectangle Overlap Checker | [Source](./Day2/overlaprectanglechecker.java) | Coordinate geometry, min/max |

### Day 3 — Seasonal Decision Logic

| No. | Problem | Java Solution | Problem Statement |
|:---:|---|---|---|
| 09 | Smart Thermostat Seasonal Energy Mode Selector | [Source](./Day3/Smart_Thermostat_Seasonal_Energy_Mode_Selector.java) | [Question](./Day3/09_Smart_Thermostat_Seasonal_Energy_Mode_Selector.txt) |

## Scenario-Based Exercises

<details>
<summary><b>Day 1 — Exercise details</b></summary>

| Exercise | Objective | Expected sample result |
|---|---|---|
| Income Tax | Apply progressive tax bands and 4% cess | Total tax: Rs 104,000 |
| Freight Cargo | Combine zone rates, heavy-load fees, hazardous fees and priority multiplier | Rs 2,110 |
| Calendar Rollover | Calculate the next date with leap-year and year-end handling | 28-02-2024 → 29-02-2024 |
| Clock Angle | Calculate the smaller angle between clock hands | 3:30 → 75° |

</details>

<details>
<summary><b>Day 2 — Exercise details</b></summary>

| Exercise | Objective | Expected sample result |
|---|---|---|
| Loan Approval | Classify applications using credit score, income and debt ratio | Approved (Prime 9.0%) |
| Quadratic Roots | Determine root nature using the discriminant | Roots: 3.00 and 2.00 |
| Hotel Tariff | Calculate room charges with seasonal and optional extras | Rs 17,550 for 3 nights |
| Rectangle Overlap | Detect overlapping floor zones and calculate intersection area | 4 sq.m |

</details>

<details open>
<summary><b>Day 3 — Smart Thermostat Seasonal Energy Mode Selector</b></summary>

Select the operating mode based on season and indoor temperature.

| Season | Room Temperature | Operating Mode |
|---|---|---|
| Summer (S) | Above 28°C | High Cool |
| Summer (S) | 23–28°C | Eco Cool |
| Summer (S) | Below 23°C | Fan Only |
| Winter (W) | Below 16°C | High Heat |
| Winter (W) | 16–22°C | Eco Heat |
| Winter (W) | Above 22°C | Fan Only |

**Sample Input:** Season: S, Room Temperature: 26°C

**Expected Output:**

```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

The problem statement does not specify numerical target-temperature values.

</details>

## Repository Structure

```text
Birdgelabz-CG-Traning/
├── Day1/
│   ├── cargotariff.java
│   ├── clockangle.java
│   ├── rollovercalculator.java
│   └── taxcalculator.java
├── Day2/
│   ├── hotelroomtariff.java
│   ├── loanapprovalriskscreener.java
│   ├── overlaprectanglechecker.java
│   ├── rootnatureandvaluefinder.java
│   ├── q5.java
│   ├── q5.txt
│   ├── q6.java
│   ├── q7.java
│   ├── q7.txt
│   ├── q8.java
│   └── q8.txt
├── Day3/
│   ├── 09_Smart_Thermostat_Seasonal_Energy_Mode_Selector.txt
│   └── Smart_Thermostat_Seasonal_Energy_Mode_Selector.java
├── .gitignore
└── README.md
```

The tree focuses on source files and problem statements; generated `.class` files are omitted.

## Java Concepts Covered

- Variables, primitive data types and arithmetic operators
- Console input and formatted output
- `if`, `else if`, `else` and nested conditional statements
- Relational and logical operators
- Mathematical expressions, percentages and geometric calculations
- Boundary conditions and scenario-based decision making

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Git
- Any Java-compatible IDE or text editor

### Clone the Repository

```bash
git clone https://github.com/anjha1/Birdgelabz-CG-Traning.git
cd Birdgelabz-CG-Traning
```

### Compile and Run

For example, if the thermostat source declares `package Day3;` and its class matches its filename, run from the repository root:

```powershell
javac Day3/Smart_Thermostat_Seasonal_Energy_Mode_Selector.java
java Day3.Smart_Thermostat_Seasonal_Energy_Mode_Selector
```

If the source has no package declaration, run it using:

```powershell
cd Day3
javac Smart_Thermostat_Seasonal_Energy_Mode_Selector.java
java Smart_Thermostat_Seasonal_Energy_Mode_Selector
```

Use the actual package and class declarations for each exercise. Sample results above describe the problem requirements, not independently verified execution results.

## Author

**Achhuta Nand Jha**

B.Tech — Computer Science and Engineering (Data Analytics)

[![GitHub](https://img.shields.io/badge/GitHub-anjha1-181717?logo=github)](https://github.com/anjha1)

---

<div align="center">

**Learning by building. Improving through practice.**

</div>
