# Mastering GitHub Copilot – Prompts, Patterns & Pitfalls

---

## Session Overview

**Duration:** 2 Hours

**Topics:**
- Why prompting matters in coding
- Prompt patterns every developer should know
- Demo: weak vs strong prompts
- Pitfalls & misconceptions

---

# Part 1: Why Prompting Matters

---

## The Importance of Prompting
- Copilot's suggestions depend on prompt quality
- Better prompts → better, safer, more useful code

**Generic vs Context-Rich**

**Weak Prompt:**
```java
// function to validate email
```

**Strong Prompt:**
```java
/**
 * Validates email address according to RFC 5322 standard
 * Requirements, edge cases, documentation
 */
```

---

# Generic vs Context-Rich Example

**Generic Prompt Output:**
```java
public boolean validateEmail(String email) {
    return email.contains("@");
}
```

**Context-Rich Output:**
- Regex, null checks, max length, no double dots, based on requirements

**Best Practice:**
- Add requirements, data structures, edge case details into your prompt

---

# Part 2: Prompt Patterns Every Developer Should Know

---

## 1. Role-Based Prompting

**Example:**
```java
// Act as a Spring Boot expert. Create a RESTful User controller
// Include: CRUD, validation, best practices
```

When to use:
- Domain-specific problems
- Need expert best practices

---

## 2. Context-Rich Prompting

Give Copilot:
- Existing entities, code
- Data examples
- Business logic constraints

**Example:**
```java
// User entity fields: id, username, email.
// Create repository with custom query methods: findByEmail, findByUsernameContaining
```

---

## 3. Stepwise Prompting

Break down tasks into steps:
- Define data models
- Implement core logic
- Add error handling, validation

**Example:**
```java
// Step 1: Define PaymentRequest class
// Step 2: Implement processPayment(PaymentRequest)
// Step 3: Add custom exceptions for errors
```

---

## 4. Chain-of-Action Prompts

Ask Copilot to:
- Generate code → tests → documentation → refactor

**Example:**
```java
// Create registerUser method
// Test cases: success, already exists, invalid input
// Add JavaDoc
// Review for performance
```

---

## 5. Review + Refine Loop

Use chat for iteration:
- Ask Copilot to review for bugs, performance, security
- Apply improvements and test

**Example:**
```java
// Review this CSV parser for errors and performance issues
```

---

# Part 3: Demo – Weak vs Strong Prompts

---

## Building a Product Search API

**Weak Prompt:**
```java
// create product search api
```
- Copilot output: minimal features, poor validation, no pagination/sorting

**Strong Prompt:**
```java
/**
 * Product search API endpoint
 * Requirements: search by name, filters, pagination, validation, error handling
 * Return paginated results
 */
```
- Copilot output: robust, secure, optimized, production-ready

---

# Part 4: Pitfalls & Misconceptions

---

## Common Pitfalls
- Over-reliance on Copilot: always review & test
- Hallucinations: AI may invent or "guess" APIs/classes
- Misuse of outdated patterns
- Neglecting security checks
- IP and licensing issues

---

## Security & IP Concerns

**Security:**
- Hardcoded keys and passwords
- SQL injection
- Unsafe deserialization

**How to Avoid:**
- Always enable duplication filter
- Review code references
- Never commit blindly
- Use parameterized queries

---

# Part 5: Hands-On Exercise

---

## Practice Applying Each Pattern
- Role-based prompt: create BlogPost entity (fields, annotations)
- Context-rich: service with filters
- Stepwise: validation, sanitization, duplicates
- Chain-of-Action: write code, tests, docs
- Review+refine: optimize for scale and security

---

# Key Takeaways

- Good prompts = good code
- Add requirements, context, and examples
- Use stepwise and chain-of-action to get robust code
- Always test and review suggestions
- Stay aware of licensing and security
