package org.kutikuti;

import org.kutikuti.entity.Person;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Learning Spring Expression Language (SpEL) ===\n");
        
//      Step 1: Create the SpEL Parser
//      Its job is to take a raw string like "1+1" and parse it.
//      What is the meaning of parse it?
//      It means checking for errors and preparing it for evaluation.
//      The result of parsing is an Expression object that can be evaluated later.

//      The SpelExpressionParser is the standard implementation of the ExpressionParser interface for SpEL.
//      It provides methods to parse expressions from strings and create Expression objects.
//
        ExpressionParser parser = new SpelExpressionParser();
        
        // ===== 1. LITERALS & BASIC OPERATIONS =====
        System.out.println("1. LITERALS & BASIC OPERATIONS:");
//      input - String output - Expression object
//      SpelParseException: Expression [Hello SpEL!] @6: EL1041E: After parsing a valid expression, there is still more data
//      in the expression: 'SpEL'
//      Notice the single quotes '' inside the double quotes ""

//        Expression expression1 = parser.parseExpression("Hello SpEL!"); // String literal
        Expression expression1 = parser.parseExpression("'Hello SpEL!'"); // String literal
//      asking the expression to give you the final result
        System.out.println("Expression : " + expression1.getExpressionString());
        System.out.println("Result : " + expression1.getValue());


        Expression expression2 = parser.parseExpression("123"); // Number literal
        System.out.println("Expression : " + expression2.getExpressionString());
        System.out.println("Result : " + expression2.getValue());

        Expression expression3 = parser.parseExpression("true"); // Boolean literal
        System.out.println("Expression : " + expression3.getExpressionString());
        System.out.println("Result : " + expression3.getValue());

        Expression expression4 = parser.parseExpression("10 + 20"); // Arithmetic
        System.out.println("Expression : " + expression4.getExpressionString());
        System.out.println("Result : " + expression4.getValue());

        Expression expression5 = parser.parseExpression("100 - 50 * 2"); // Operator precedence
        System.out.println("Expression : " + expression5.getExpressionString());
        System.out.println("Result : " + expression5.getValue());

        Expression expression6 = parser.parseExpression("true AND false"); // Logical operators
        System.out.println("Expression : " + expression6.getExpressionString());
        System.out.println("Result : " + expression6.getValue());

        Expression expression7 = parser.parseExpression("10 > 5"); // Comparison
        System.out.println("Expression : " + expression7.getExpressionString());
        System.out.println("Result : " + expression7.getValue());

        System.out.println();
        
//      //  ===== 2. VARIABLES & CONTEXT =====
        System.out.println("2. VARIABLES & CONTEXT:");

//      If the ExpressionParser is the engine, then the EvaluationContext is the environment or data source
//      where the engine looks at to find value.
//      Simply, it is a context object that holds all the "background information" needed to evaluate
//      expressions, such as variables, functions, and the root object.
//      You can create an EvaluationContext and set variables in it, which can then be accessed
//      by expressions using the # symbol.
        StandardEvaluationContext context = new StandardEvaluationContext();
        context.setVariable("name", "Alice");
        context.setVariable("age", 25);
        Expression expression8 = parser.parseExpression("#name"); // Access variable with #
        System.out.println("Expression : " + expression8.getExpressionString());
//        System.out.println("Result : " + expression8.getValue()); // Result : null
        System.out.println("Result : " + expression8.getValue(context)); // Result : Alice
        Expression expression9 = parser.parseExpression("#age > 18"); // Use variables in expressions
        System.out.println("Expression : " + expression9.getExpressionString());
//        System.out.println("Result : " + expression9.getValue()); // Result : false
        System.out.println("Result : " + expression9.getValue(context));

        System.out.println();
        
        // ===== 3. OBJECT PROPERTIES =====
        System.out.println("3. OBJECT PROPERTIES:");
        Person person = new Person("Bob", 30, "Engineering");
//      When you want to evaluate expressions that involve object properties, you need to set the
//      root object in the EvaluationContext.
//      The root object is the default object that SpEL will use when evaluating expressions
//      that don't explicitly specify a variable.
//      In this case, we set the root object to be our Person instance, so we can access its
//      properties directly in the expressions.
//      For example, if we want to access the name property of the person object, we can simply
//      write "name" in the expression, and SpEL will look for a property called name in the root
//      object (which is our Person instance) and return its value.
//      This allows us to easily work with object properties and call methods on them using SpEL.
//      Here we have set a person object as the root object.
        context = new StandardEvaluationContext(person);
        Expression expression10 = parser.parseExpression("name"); // Access object property
        System.out.println("Expression : " + expression10.getExpressionString());
//      Exception in thread "main" org.springframework.expression.spel.SpelEvaluationException: EL1007E: Property or field 'name' cannot be found on null
//        System.out.println("Result : " + expression10.getValue());
        System.out.println("Result : " + expression10.getValue(person));
//      another way
//        System.out.println("Result : " + expression10.getValue(context));
        Expression expression11 = parser.parseExpression("age");
        System.out.println("Expression : " + expression11.getExpressionString());
        System.out.println("Result : " + expression11.getValue(context));
        Expression expression12 = parser.parseExpression("department");
        System.out.println("Expression : " + expression12.getExpressionString());
        System.out.println("Result : " + expression12.getValue(person));
        Expression expression13 = parser.parseExpression("name.length()"); // Call methods on properties
        System.out.println("Expression : " + expression13.getExpressionString());
        System.out.println("Result : " + expression13.getValue(context));
        System.out.println();
        
        // ===== 4. LISTS & COLLECTIONS =====
        System.out.println("4. LISTS & COLLECTIONS:");
        context = new StandardEvaluationContext();
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
        context.setVariable("numbers", numbers);
        Expression expression14 = parser.parseExpression("#numbers[0]"); // Index access
        System.out.println("Expression : " + expression14.getExpressionString());
//      Exception in thread "main" org.springframework.expression.spel.SpelEvaluationException: EL1012E: Cannot index into a null value
//        System.out.println("Result : " + expression14.getValue());
//        System.out.println("Result : " + expression14.getValue(numbers));
        System.out.println("Result : " + expression14.getValue(context));
        Expression expression15 = parser.parseExpression("#numbers.size()"); // Call methods
        System.out.println("Expression : " + expression15.getExpressionString());
        System.out.println("Result : " + expression15.getValue(context));

//        Exception in
//        thread "main" org.springframework.expression.spel.SpelParseException: Expression [#numbers.![# * 2]] @13: EL1043E: Unexpected token.
//        Expected 'identifier' but was 'star(*)'
//        parser.parseExpression("#numbers.?[# > 25]"); // Selection (filter)
        Expression expression16 = parser.parseExpression("#numbers.?[#this > 25]"); // Selection (filter)
        System.out.println("Expression : " + expression16.getExpressionString());
//        Exception in thread "main" org.springframework.expression.spel.SpelEvaluationException: EL1015E: Cannot perform selection on input data of type 'null'
//        System.out.println("Result : " + expression16.getValue());
        System.out.println("Result : " + expression16.getValue(context));

        Expression expression17 = parser.parseExpression("#numbers.![#this * 2]"); // Projection (map)
        System.out.println("Expression : " + expression17.getExpressionString());
        System.out.println("Result : " + expression17.getValue(context));
        System.out.println();
        
        // ===== 5. MAPS =====
        System.out.println("5. MAPS:");
        Map<String, Object> map = new HashMap<>();
        map.put("city", "New York");
        map.put("population", 8_000_000);
        context.setVariable("cityData", map);
        Expression expression18 = parser.parseExpression("#cityData['city']"); // Map access
        System.out.println("Expression : " + expression18.getExpressionString());
//        Exception in thread "main" org.springframework.expression.spel.SpelEvaluationException: EL1012E: Cannot index into a null value
//        System.out.println("Result : " + expression18.getValue());
        System.out.println("Result : " + expression18.getValue(context));
        Expression expression19 = parser.parseExpression("#cityData['population']");
        System.out.println("Expression : " + expression19.getExpressionString());
        System.out.println("Result : " + expression19.getValue(context));
        System.out.println();
        
        // ===== 6. TERNARY OPERATOR =====
        System.out.println("6. TERNARY OPERATOR:");
        context = new StandardEvaluationContext();
        context.setVariable("score", 85);
        Expression expression = parser.parseExpression("#score > 80 ? 'Pass' : 'Fail'");
        System.out.println("Expression : " + expression.getExpressionString());
//        System.out.println("Result : " + expression.getValue()); // Fail
        System.out.println("Result : " + expression.getValue(context));
        System.out.println();
        
        // ===== 7. REGULAR EXPRESSIONS =====
        System.out.println("7. REGULAR EXPRESSIONS:");
        context = new StandardEvaluationContext();
        context.setVariable("email", "user@example.com");
        Expression expression20 = parser.parseExpression("#email matches '^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$'");
        System.out.println("Expression : " + expression20.getExpressionString());
//        Exception in thread "main" org.springframework.expression.spel.SpelEvaluationException: EL1037E: First operand to matches operator must be a string. 'null' is not
//        System.out.println("Result : " + expression20.getValue());
        System.out.println("Result : " + expression20.getValue(context));
        System.out.println();
        
        // ===== 8. STATIC ACCESS (T operator) =====
        System.out.println("8. STATIC ACCESS (T operator):");
        Expression expression21 = parser.parseExpression("T(java.lang.Math).PI"); // Access static constants
        System.out.println("Expression : " + expression21.getExpressionString());
        System.out.println("Result : " + expression21.getValue());
        Expression expression22 = parser.parseExpression("T(java.lang.Math).sqrt(16)"); // Call static methods
        System.out.println("Expression : " + expression22.getExpressionString());
        System.out.println("Result : " + expression22.getValue());
        Expression expression23 = parser.parseExpression("T(java.lang.Integer).MAX_VALUE");
        System.out.println("Expression : " + expression23.getExpressionString());
        System.out.println("Result : " + expression23.getValue());
        System.out.println();
        
        // ===== 9. COMPLEX EXAMPLE =====
        System.out.println("9. COMPLEX EXAMPLE:");
        System.out.println("Combining multiple concepts:");
        Person p1 = new Person("Charlie", 28, "Sales");
        Person p2 = new Person("Diana", 35, "Management");
        context = new StandardEvaluationContext();
        context.setVariable("emp1", p1);
        context.setVariable("emp2", p2);
        Expression expression24 = parser.parseExpression("#emp1.name + ' earns ' + #emp1.department");
        System.out.println("Expression : " + expression24.getExpressionString());
//        Exception in thread "main" org.springframework.expression.spel.SpelEvaluationException: EL1007E: Property or field 'name' cannot be found on null
//        System.out.println("Result : " + expression24.getValue());
        System.out.println("Result : " + expression24.getValue(context));
        Expression expression25 = parser.parseExpression("#emp2.age > #emp1.age ? #emp2.name + ' is older' : #emp1.name + ' is older'");
        System.out.println("Expression : " + expression25.getExpressionString());
        System.out.println("Result : " + expression25.getValue(context));
    }
    

    

}
