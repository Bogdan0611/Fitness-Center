# Fitness Center Management System (MIP Homework 1)

This is a Java console application designed to manage a fitness center (FitZone+). It allows administrators to manage training types, trainers, and customer subscriptions.

## Features

- **Manage Training Types:** Add different types of workouts (e.g., Yoga, CrossFit) with specific intensity levels and prices.
- **Manage Trainers:** Register permanent trainers (salary-based) or external collaborators (hourly rate).
- **Manage Subscriptions:** Create Standard or Premium subscriptions for customers.
- **Reporting:** Generate a summary report of available trainings, trainers, and active subscriptions.

## Project Structure

- `Main.java`: The entry point of the application, handling the console menu.
- `FitnessCenterService.java`: Logic for managing the data.
- `Trainer.java` & subclasses: Hierarchy for different trainer types.
- `Subscription.java` & subclasses: Hierarchy for subscription plans.

## How to Run

1. Compile the Java files in the `src` folder.
2. Run `Main` class.
3. Follow the on-screen menu instructions.

## Requirements

- Java JDK 8 or higher.

---
*University Project for MIP Course.*
