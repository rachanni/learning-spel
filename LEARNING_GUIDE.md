# Spring Expression Language (SpEL) - Learning Guide

This guide explains each concept in `Main.java` step by step. Run the program and read along.

---

## What is SpEL?

**SpEL** (Spring Expression Language) is a language that lets you evaluate expressions **at runtime**. Think of it like a calculator that can:
- Do math: `10 + 20`
- Access object properties: `person.age`
- Filter lists: `numbers.?[# > 25]`
- Call methods: `name.length()`

Instead of hardcoding values, you write expressions as **strings** that are evaluated dynamically.

---

## The Core Pattern

Every SpEL usage follows 3 steps:

```java
// 1. Create a parser
ExpressionParser parser = new SpelExpressionParser();

// 2. Parse an expression (as a string)
Expression expr = parser.parseExpression("10 + 20");

// 3. Get the result
Object result = expr.getValue();  // Result: 30
```

This pattern repeats throughout the code.

---

## Concept 1: LITERALS & BASIC OPERATIONS

**What it teaches:** Basic expressions that don't need any context.

```java
evaluate(parser, "'Hello SpEL!'");    // String literal (in quotes)
evaluate(parser, "123");               // Number
evaluate(parser, "true");              // Boolean
evaluate(parser, "10 + 20");           // Math: 30
evaluate(parser, "100 - 50 * 2");      // Operator precedence: 0
evaluate(parser, "true AND false");    // Logic: false
evaluate(parser, "10 > 5");            // Comparison: true
```

**Why it matters:** These are the foundations. You learn that SpEL understands basic data types and operations.

---

## Concept 2: VARIABLES & CONTEXT

**What it teaches:** How to use variables (like `#age` or `#name`).

```java
StandardEvaluationContext context = new StandardEvaluationContext();
context.setVariable("name", "Alice");
context.setVariable("age", 25);

evaluate(parser, "#name", context);        // "Alice" (the # means "variable")
evaluate(parser, "#age > 18", context);    // true (use variables in logic)
```

**Why it matters:** This is how SpEL gets data from your Java code. You set variables once, use them in many expressions.

---

## Concept 3: OBJECT PROPERTIES

**What it teaches:** How to access properties of Java objects.

```java
Person person = new Person("Bob", 30, "Engineering");
context = new StandardEvaluationContext(person);  // Make 'person' the root object

evaluate(parser, "name", context);           // "Bob" (access getter: getName())
evaluate(parser, "age", context);            // 30
evaluate(parser, "department", context);     // "Engineering"
evaluate(parser, "name.length()", context);  // 3 (call methods on properties)
```

**Why it matters:** This is how you interact with real Java objects in SpEL expressions.

---

## Concept 4: LISTS & COLLECTIONS

**What it teaches:** Work with lists and filter/transform them.

```java
List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
context.setVariable("numbers", numbers);

evaluate(parser, "#numbers[0]", context);     // 10 (get first element)
evaluate(parser, "#numbers.size()", context); // 5 (call list methods)

// Selection (filtering): keep only items > 25
evaluate(parser, "#numbers.?[# > 25]", context); // [30, 40, 50]

// Projection (mapping): multiply each by 2
evaluate(parser, "#numbers.![# * 2]", context);  // [20, 40, 60, 80, 100]
```

**Why it matters:** The `?[...]` and `![...]` syntax is powerful for filtering and transforming collections without loops.

---

## Concept 5: MAPS

**What it teaches:** Access key-value pairs.

```java
Map<String, Object> map = new HashMap<>();
map.put("city", "New York");
map.put("population", 8_000_000);
context.setVariable("cityData", map);

evaluate(parser, "#cityData['city']", context);       // "New York"
evaluate(parser, "#cityData['population']", context); // 8000000
```

**Why it matters:** You can store and access structured data using maps.

---

## Concept 6: TERNARY OPERATOR

**What it teaches:** Conditional logic (if-then-else in one line).

```java
context.setVariable("score", 85);

// If score > 80, result is "Pass", else "Fail"
evaluate(parser, "#score > 80 ? 'Pass' : 'Fail'", context); // "Pass"
```

**Why it matters:** Quick way to express conditional expressions.

---

## Concept 7: REGULAR EXPRESSIONS

**What it teaches:** Validate strings using regex patterns.

```java
context.setVariable("email", "user@example.com");

// Check if email matches a valid email pattern
evaluate(parser, 
    "#email matches '^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$'", 
    context); // true
```

**Why it matters:** SpEL can validate strings without writing your own validation logic.

---

## Concept 8: STATIC ACCESS (T operator)

**What it teaches:** Access static constants and methods from Java classes.

```java
evaluate(parser, "T(java.lang.Math).PI");        // 3.14159... (static constant)
evaluate(parser, "T(java.lang.Math).sqrt(16)");  // 4.0 (static method)
evaluate(parser, "T(java.lang.Integer).MAX_VALUE"); // 2147483647
```

**Why it matters:** You can use Java's built-in utilities (Math, Integer, etc.) directly in expressions.

---

## Concept 9: COMPLEX EXAMPLE

**What it teaches:** Combining all concepts together in realistic code.

```java
Person p1 = new Person("Charlie", 28, "Sales");
Person p2 = new Person("Diana", 35, "Management");
context.setVariable("emp1", p1);
context.setVariable("emp2", p2);

// Combine variables, properties, and operators
evaluate(parser, "#emp1.name + ' earns ' + #emp1.department", context);
// Result: "Charlie earns Sales"

// Use ternary + comparisons + properties
evaluate(parser, 
    "#emp2.age > #emp1.age ? #emp2.name + ' is older' : #emp1.name + ' is older'", 
    context);
// Result: "Diana is older"
```

**Why it matters:** Real-world SpEL uses multiple features together.

---

## How to Learn

1. **Run the program**: `mvn clean compile exec:java -Dexec.mainClass="org.kutikuti.Main"`
2. **Look at each section output**: See what the input expression looks like and what result it produces.
3. **Modify `Main.java`**: Add new expressions to the `evaluate()` calls to experiment.
4. **Try one concept at a time**: Don't try to understand everything at once.

---

## Quick Syntax Reference

| Syntax | Meaning |
|--------|---------|
| `#varName` | Access a variable |
| `.property` | Access object property |
| `[index]` | Get element from list/map |
| `.method()` | Call a method |
| `.?[...]` | Filter list (selection) |
| `.![...]` | Transform list (projection) |
| `condition ? true_value : false_value` | Ternary operator |
| `matches 'regex'` | Regex matching |
| `T(ClassName)` | Access static members |

---

## Next Steps

Once you understand these 9 concepts, you can:
- Use SpEL in Spring Framework (for validation, configuration, etc.)
- Write powerful expressions without lots of Java code
- Filter and transform data dynamically at runtime

Good luck with your learning!

