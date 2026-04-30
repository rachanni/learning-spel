# Learning SpEL - Quick Start

## What You Have

- **`Main.java`** — 9 hands-on SpEL examples (100+ lines)
- **`LEARNING_GUIDE.md`** — Step-by-step explanation of each example ⭐ **START HERE**
- **`AGENTS.md`** — Documentation for AI code editors
- **`pom.xml`** — Maven configuration with SpEL dependency

## Get Started in 3 Steps

### 1. Read the Learning Guide First
Open **`LEARNING_GUIDE.md`** and read through the 9 concepts before running any code. Each concept has:
- What it teaches
- Code examples
- Why it matters

### 2. Run the Program
```powershell
mvn clean compile exec:java -Dexec.mainClass="org.kutikuti.Main"
```

You'll see output like:
```
=== Learning Spring Expression Language (SpEL) ===

1. LITERALS & BASIC OPERATIONS:
  Expression: 'Hello SpEL!'
  Result: Hello SpEL!
  
  Expression: 10 + 20
  Result: 30
  ...
```

### 3. Experiment
Edit `Main.java` and add new expressions to learn:
```java
// Try inside any section:
evaluate(parser, "10 * 5");  // Add this to test
evaluate(parser, "'your' + ' text'");  // String concatenation
```

Then run again to see results.

---

## Understanding the Code Structure

```
Main.java structure:
├── main() method
│   ├── Create parser
│   ├── Section 1: Literals & Operations
│   ├── Section 2: Variables & Context
│   ├── Section 3: Object Properties
│   ├── ... (9 sections total)
│   └── evaluate() helper method (runs expressions)
└── Person class (example POJO)
```

Each section:
1. Sets up data if needed
2. Calls `evaluate()` multiple times with different expressions
3. The `evaluate()` helper prints the expression + result

---

## Common Tasks

### Want to understand one concept deeper?
1. Find it in `LEARNING_GUIDE.md`
2. Look at the corresponding section in `Main.java`
3. Modify the expressions and re-run

### Want to add a new example?
1. Add a new section in `Main.java` (copy the format of section 1-9)
2. Call `evaluate()` with your expression
3. Add documentation to `LEARNING_GUIDE.md`

### Getting an error?
Check `LEARNING_GUIDE.md` for the correct syntax of that feature.

---

## Learning Path

**Recommended order:**
1. Concepts 1-3 (basics + objects)
2. Concepts 4-5 (collections + maps)
3. Concepts 6-8 (conditionals + regex + static access)
4. Concept 9 (combining everything)

Don't rush! Experiment with each concept.

---

Good luck! 🚀

