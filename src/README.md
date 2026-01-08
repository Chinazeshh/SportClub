# Sports Club Management System

## Description
This project is a Java application for managing a sports club (Assignment 2).
It demonstrates Object-Oriented Programming principles: Inheritance, Polymorphism, and Encapsulation.

**Topic:** Sports Club Management System (Sport, Athlete, SportsClub).

## Features & Requirements
This project implements the following requirements:
* **Data Abstraction:** Used an abstract class `Athlete`.
* **Encapsulation:** All fields are private with getters/setters.
* **Inheritance:** `FootballPlayers` and `MmaFighters` inherit from `Athlete`.
* **Polymorphism:** The system works with an array of different athletes.
* **Searching & Filtering:** Can find athletes by name or filter by sport.
* **Sorting:** Implements Bubble Sort to sort athletes by age.
* **Overridden Methods:** `toString()`, `equals()`, and `hashCode()` are implemented.

## How to Run

1.  Compile the files:
    ```bash
    javac Main.java Athlete.java Sport.java SportsClub.java FootballPlayers.java MmaFighters.java
    ```

2.  Run the program:
    ```bash
    java Main
    ```

## Author
* **Name:** Shyngyskhan Zharylgassyn
* **Group:** SE-2504