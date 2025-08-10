// Main function - entry point of the program
fun main() {
    // Declare a string variable 'name' and assign it the value "Alice"
    val name = "Alice"
    // Declare an integer variable 'age' and assign it the value 30
    val age = 30

    // Check if the person's age is 18 or greater (adult age)
    if (age >= 18) {
        // If condition is true, print that the person is an adult using string interpolation
        println("$name is an adult.")
    } else {
        // If condition is false, print that the person is a minor using string interpolation
        println("$name is a minor.")
    }
}
