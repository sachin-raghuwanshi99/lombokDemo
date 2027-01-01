# Lombok Demo – Simplifying Java Development

## About the Project

This repository contains my practical exploration of **Project Lombok**, a Java library that helps reduce boilerplate code through annotations.

As part of my learning journey with the Spring ecosystem, I explored Lombok using **Spring Tool Suite (STS)** and experimented with different annotations to understand how they simplify Java class development.

## What is Project Lombok?

Project Lombok is a Java library that automatically generates commonly used code during compilation through annotations.

Instead of manually writing repetitive code such as getters, setters, constructors, and `toString()` methods, developers can use Lombok annotations to make their classes cleaner and more maintainable.

## Lombok Annotations Covered

| Annotation | Purpose |
|---|---|
| `@Getter` | Automatically generates getter methods. |
| `@Setter` | Automatically generates setter methods. |
| `@NoArgsConstructor` | Creates a no-argument constructor. |
| `@AllArgsConstructor` | Creates a constructor with parameters for all fields. |
| `@RequiredArgsConstructor` | Creates a constructor for final and `@NonNull` fields. |
| `@ToString` | Generates the `toString()` method. |
| `@EqualsAndHashCode` | Generates `equals()` and `hashCode()` methods. |
| `@Data` | Combines getters, setters, `toString()`, `equals()`, `hashCode()`, and a required-arguments constructor. |
| `@Value` | Creates an immutable class with final fields and getter methods. |
| `@Builder` | Provides the Builder pattern for object creation. |
| `@Slf4j` | Automatically creates an SLF4J logger instance. |
| `@SneakyThrows` | Allows checked exceptions to be thrown without explicitly declaring them. |
| `@NonNull` | Adds null checks in supported generated code. |

## Practical Implementation

I experimented with the `@Value` annotation using a simple `User` class.

```java
package com.example.dto;

import lombok.Value;

@Value
public class User {

    private int age;

    private String name = "Shivam";
}
```

### What does `@Value` do here?

- Makes the class immutable by default.
- Makes fields private and final.
- Generates getter methods.
- Generates `toString()`, `equals()`, and `hashCode()` methods.
- Generates an all-arguments constructor, subject to Java field initialization rules.

Unlike `@Data`, `@Value` does not generate setter methods.

## Technologies and Tools

- Java
- Project Lombok
- Spring Tool Suite (STS)
- Maven
- Git and GitHub

## Key Learnings

1. Understanding how Lombok reduces repetitive Java code.
2. Exploring annotation-based code generation.
3. Understanding the difference between mutable and immutable classes.
4. Learning how annotations such as `@Data` and `@Value` differ.
5. Getting familiar with Lombok integration in Spring Tool Suite.

## Purpose

This project is part of my continuous learning journey in Java development and the Spring ecosystem. It serves as a practical reference for understanding and using Lombok annotations.

---

**Learning by building, one concept at a time.**