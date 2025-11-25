package com.tenantmanagement

/**
 * Lab 1: Kotlin Fundamentals - Tenant Management System
 * 
 * This file demonstrates core Kotlin concepts through a simplified
 * tenant management system. Each task builds upon fundamental programming
 * concepts that are essential for Android development.
 */

fun main() {
    // ============================================================
    // TASK 1: Setup Kotlin
    // ============================================================
    // The main() function is the entry point of a Kotlin program.
    // When you run this program, execution starts here.
    // In Android apps, the entry point is typically the Activity's onCreate(),
    // but standalone Kotlin programs use main().
    println("Welcome to Tenant Management System - Group X")
    println() // Empty line for readability

    // ============================================================
    // TASK 2: Variables (val vs var)
    // ============================================================
    // 'val' creates an immutable (read-only) variable - once assigned, it cannot be changed.
    // This is similar to 'final' in Java. Use 'val' by default for safety.
    val tenantName: String = "John Doe"
    println("Task 2: Variables")
    println("Tenant Name (val): $tenantName")
    
    // 'var' creates a mutable (changeable) variable - its value can be reassigned.
    // Use 'var' only when you need to change the value later.
    var rentBalance: Double = 5000.0
    println("Initial Rent Balance (var): $rentBalance")
    
    // This reassignment works because rentBalance is declared with 'var'
    rentBalance = 7500.0
    println("Updated Rent Balance (var): $rentBalance")
    
    // Uncommenting the line below would cause a compilation error:
    // tenantName = "Jane Smith"  // Error: Val cannot be reassigned
    // This is because 'val' makes the variable immutable - it protects against
    // accidental changes, making code safer and easier to reason about.
    println("Note: tenantName cannot be reassigned because it's declared with 'val'")
    println()

    // ============================================================
    // TASK 3: Data Types
    // ============================================================
    // Kotlin has built-in data types for different kinds of information.
    // Understanding these types helps you choose the right one for your data.
    
    println("Task 3: Data Types")
    
    // Int: Stores whole numbers (integers) without decimal points.
    // Perfect for counting things like number of tenants.
    val numberOfTenants: Int = 25
    println("Number of Tenants (Int): $numberOfTenants")
    
    // Double: Stores floating-point numbers (numbers with decimals).
    // Used for precise calculations like money amounts.
    val rentPerMonth: Double = 15000.50
    println("Rent Per Month (Double): $rentPerMonth")
    
    // Boolean: Stores only two values - true or false.
    // Perfect for yes/no questions or on/off states.
    val rentPaid: Boolean = true
    println("Rent Paid (Boolean): $rentPaid")
    
    // String: Stores text (sequences of characters).
    // Used for names, addresses, descriptions - any text data.
    val blockName: String = "Sunset Apartments"
    println("Block Name (String): $blockName")
    
    // Char: Stores a single character (letter, digit, or symbol).
    // Useful for single-character codes or identifiers.
    val blockCode: Char = 'A'
    println("Block Code (Char): $blockCode")
    println()

    // ============================================================
    // TASK 4: Operators
    // ============================================================
    // Operators are symbols that perform operations on values.
    // They help you perform calculations and make decisions in your code.
    
    println("Task 4: Operators")
    
    // Arithmetic Operators: Perform mathematical calculations
    // + (addition), - (subtraction), * (multiplication), / (division)
    val monthlyRent: Double = 15000.0
    val annualRent: Double = monthlyRent * 12  // Multiply monthly rent by 12 months
    println("Monthly Rent: $monthlyRent")
    println("Annual Rent (monthlyRent * 12): $annualRent")
    
    // Comparison Operators: Compare two values and return true or false
    // > (greater than), < (less than), == (equal to), != (not equal to)
    val rentBalanceCheck: Boolean = rentBalance > 0
    println("Is Rent Balance > 0? (rentBalance > 0): $rentBalanceCheck")
    // This helps us check if a tenant owes money
    
    // Logical Operators: Combine or modify boolean values
    // && (AND), || (OR), ! (NOT)
    val signedContract: Boolean = true
    val canMoveIn: Boolean = rentPaid && signedContract  // Both must be true
    println("Rent Paid: $rentPaid")
    println("Signed Contract: $signedContract")
    println("Can Move In? (rentPaid && signedContract): $canMoveIn")
    // The && operator means BOTH conditions must be true for the result to be true
    // This is useful for checking multiple requirements before allowing an action
    println()

    // ============================================================
    // TASK 5: Conditionals and Loops
    // ============================================================
    // Control structures help your program make decisions and repeat actions.
    // They're essential for creating interactive and dynamic applications.
    
    println("Task 5: Conditionals and Loops")
    
    // if/else: Makes decisions based on conditions
    // This helps automate decision-making in tenant management
    println("\n--- if/else Statement ---")
    if (rentBalance == 0.0) {
        println("Rent fully paid")
    } else {
        println("Payment pending")
    }
    // In a real system, this would trigger different actions:
    // - If paid: send confirmation, update records
    // - If pending: send reminder, flag for follow-up
    
    // when: Like a switch statement, but more powerful
    // Useful for handling multiple specific cases
    println("\n--- when Expression ---")
    val currentBlock: Char = 'A'
    when (currentBlock) {
        'A' -> println("Managing Block A - 20 units available")
        'B' -> println("Managing Block B - 15 units available")
        else -> println("Managing other blocks - Limited availability")
    }
    // In tenant management, this helps route requests to the right block manager
    // or apply block-specific rules (different rent rates, amenities, etc.)
    
    // for loop: Iterates through a collection of items
    // Perfect for processing multiple tenants at once
    println("\n--- for Loop ---")
    val tenantNames: List<String> = listOf("Alice", "Bob", "Charlie", "Diana")
    println("Tenant List:")
    for (name in tenantNames) {
        println("  - $name")
    }
    // In practice, you'd use this to:
    // - Send bulk emails to all tenants
    // - Generate monthly reports for each tenant
    // - Process rent payments for multiple tenants
    
    // while loop: Repeats code while a condition is true
    // Useful for processing until a goal is reached
    println("\n--- while Loop ---")
    var remainingBalance: Double = 10000.0
    val monthlyPayment: Double = 2000.0
    var monthsToPay: Int = 0
    println("Simulating rent payment plan:")
    println("Starting balance: $remainingBalance")
    while (remainingBalance > 0) {
        remainingBalance -= monthlyPayment  // Subtract monthly payment
        monthsToPay++
        println("  Month $monthsToPay: Balance remaining = $remainingBalance")
    }
    println("Total months to pay off: $monthsToPay")
    // This simulates a payment plan calculator - useful for tenants
    // who want to pay off their balance in installments
    
    // do-while loop: Executes at least once, then checks condition
    // Guarantees the code runs at least one time
    println("\n--- do-while Loop ---")
    var reminderCount: Int = 0
    do {
        reminderCount++
        println("Reminder sent #$reminderCount")
    } while (reminderCount < 1)
    println("At least one reminder sent")
    // In tenant management, this ensures every tenant gets at least one
    // payment reminder, even if they've already paid
    println()

    // ============================================================
    // TASK 6: Lists & Arrays
    // ============================================================
    // Lists and Arrays are collections that store multiple values.
    // They're essential for managing groups of related data.
    
    println("Task 6: Lists & Arrays")
    
    // Mutable List: Can add, remove, and modify items
    // Perfect for dynamic data that changes over time
    println("\n--- Mutable List (tenant names) ---")
    val tenantList: MutableList<String> = mutableListOf("Alice", "Bob", "Charlie")
    println("Initial list: $tenantList")
    
    // Adding an item to the list
    tenantList.add("Diana")
    println("After adding 'Diana': $tenantList")
    
    // Removing an item from the list
    tenantList.remove("Bob")
    println("After removing 'Bob': $tenantList")
    // Lists are ideal for tenant names because:
    // - The number of tenants changes (people move in/out)
    // - You need to add/remove tenants frequently
    // - Order might matter (e.g., by move-in date)
    
    // Array: Fixed-size collection, more memory-efficient
    // Good for data that doesn't change size
    println("\n--- Array (rent balances) ---")
    val rentBalances: Array<Double> = arrayOf(5000.0, 7500.0, 0.0, 3000.0)
    
    // Printing array normally shows object reference
    println("Array printed normally: $rentBalances")
    // This shows something like [Ljava.lang.Double;@... which isn't helpful
    
    // Using contentToString() shows the actual values
    println("Array using contentToString(): ${rentBalances.contentToString()}")
    // This shows: [5000.0, 7500.0, 0.0, 3000.0] - much more readable!
    
    // Arrays are good for rent balances because:
    // - You might have a fixed number of units (e.g., 4 units)
    // - Each position represents a specific unit
    // - Arrays are slightly more memory-efficient for fixed-size data
    
    // Key difference:
    // - Lists print nicely by default: [Alice, Bob, Charlie]
    // - Arrays need contentToString() to show values clearly
    // - Lists are more flexible (add/remove easily)
    // - Arrays are more efficient for fixed-size data
    println()

    // ============================================================
    // TASK 7: Null Safety
    // ============================================================
    // Null safety prevents crashes from null pointer exceptions.
    // It's one of Kotlin's most important safety features.
    
    println("Task 7: Null Safety")
    
    // Nullable variable: Can hold a value OR null (no value)
    // The ? after String means this variable can be null
    val tenantEmail: String? = null  // No email provided yet
    
    // Safe call operator (?.) - Only calls the method if the value is not null
    // If the value is null, it returns null instead of crashing
    println("Email length using safe call: ${tenantEmail?.length}")
    // Since tenantEmail is null, this prints "null" instead of crashing
    // In Java, this would throw a NullPointerException!
    
    // Elvis operator (?:) - Provides a default value when null
    // If the left side is null, use the right side instead
    val emailDisplay: String = tenantEmail ?: "No email provided"
    println("Email display (using Elvis operator): $emailDisplay")
    // This is like saying: "Use tenantEmail if it exists, otherwise use 'No email provided'"
    
    // Why null safety matters in tenant management:
    // - Not all tenants provide email addresses (some prefer phone)
    // - Without null safety, trying to use a null email would crash the app
    // - Safe calls and Elvis operator let you handle missing data gracefully
    // - This prevents runtime crashes and improves user experience
    
    // Example with a non-null email:
    val tenantEmail2: String? = "john.doe@example.com"
    println("\nExample with provided email:")
    println("Email length: ${tenantEmail2?.length}")
    println("Email display: ${tenantEmail2 ?: "No email provided"}")
    
    println("\n=== Lab 1 Complete ===")
    println("All tasks demonstrated successfully!")
}

