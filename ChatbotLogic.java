

public class ChatbotLogic {

    public String getResponse(String question) {

        question = question.toLowerCase().trim();
        question = question.replaceAll("[?!.,]", "");
        question = question.replaceAll("\\s+", " ");

        // Greetings
        if (question.equals("hi")
                || question.equals("hello")
                || question.equals("hey")
                || question.equals("heyy")
                || question.equals("heyyy")) {

            return "Hello! Welcome to C Language Chatbot. Ask me anything about C.";

        }

        // Goodbye
        else if (question.equals("bye")
                || question.equals("goodbye")) {

            return "Goodbye! Keep learning C programming.";

        }

        // Help
        else if (question.equals("help")) {

            return "You can ask me about C, variables, data types, int, float, char, printf, scanf, loops, arrays, functions, pointers, strings and more.";

        }

        // 1. C Language
        else if (question.equals("what is c")
                || question.equals("define c")
                || question.equals("explain c")
                || question.equals("tell me about c")
                || question.equals("what is c language")
                || question.equals("explain c language")
                || question.equals("describe c")) {

            return "C is a general-purpose procedural programming language developed by Dennis Ritchie in 1972.";

        }

        // 2. Developer of C
        else if (question.equals("who developed c")
                || question.equals("who invented c")
                || question.equals("who created c")
                || question.equals("father of c")
                || question.equals("who is the father of c")) {

            return "C language was developed by Dennis Ritchie at Bell Labs in 1972.";

        }

        // 3. Variable
        else if (question.equals("what is variable")
                || question.equals("define variable")
                || question.equals("explain variable")
                || question.equals("tell me about variable")) {

            return "A variable is a named memory location used to store data.";

        }

        // 4. Data Types
        else if (question.equals("what is data type")
                || question.equals("define data type")
                || question.equals("explain data types")
                || question.equals("types of data")) {

            return "Data types define the type of data a variable can store. Examples are:\n\n"
                    + "int: int is a data type used to store integer or whole number values.\n"
                    + "float: float is a data type used to store decimal numbers.\n"
                    + "char: char is a data type used to store a single character.\n"
                    + "double: double is a data type used to store decimal numbers with higher precision.";

        }

        // 5. Integer
        else if (question.equals("what is int")
                || question.equals("define int")
                || question.equals("explain int")
                || question.equals("what is integer")) {

            return "int is a data type used to store integer or whole number values.";

        }

        // 6. Float
        else if (question.equals("what is float")
                || question.equals("define float")
                || question.equals("explain float")) {

            return "float is a data type used to store decimal numbers.";

        }

        // 7. Character
        else if (question.equals("what is char")
                || question.equals("define char")
                || question.equals("explain char")
                || question.equals("what is character")) {

            return "char is a data type used to store a single character.";

        }

        // 8. Printf
        else if (question.equals("what is printf")
                || question.equals("define printf")
                || question.equals("explain printf")
                || question.equals("use of printf")) {

            return "printf() is a standard output function in C language used to display information or results on the screen.\n\n"
                    + "It is declared in the stdio.h header file.\n\n"
                    + "Syntax:\n"
                    + "printf(\"format string\", variables);";

        }

        // 9. Scanf
        else if (question.equals("what is scanf")
                || question.equals("define scanf")
                || question.equals("explain scanf")
                || question.equals("use of scanf")) {

            return "scanf() is a standard input function in C language used to accept input from the user through the keyboard.\n\n"
                    + "It is declared in the stdio.h header file.\n\n"
                    + "Syntax:\n"
                    + "scanf(\"format specifier\", &variable);";

        }

        // 10. Structure of C Program
        else if (question.equals("what is the structure of a c program")
                || question.equals("explain the structure of a c program")
                || question.equals("describe the structure of a c program")
                || question.equals("give me the structure of a c program")) {

            return "The structure of a C program consists of the following components:\n\n"
                    + "1. Preprocessor Directives: These are lines that begin with # and are used to include header files or define constants.\n\n"
                    + "2. Global Declarations: Variables and functions that are declared outside of any function and can be accessed throughout the program.\n\n"
                    + "3. Main Function: The entry point of the program where execution begins. It is defined as int main() { ... }.\n\n"
                    + "4. Function Definitions: The actual implementation of functions that perform specific tasks.\n\n"
                    + "5. Statements and Expressions: The code inside functions that performs operations, calculations, and controls the flow of the program.\n\n"
                    + "6. Comments: Lines that are ignored by the compiler and are used to explain the code for better understanding.";

        }

        // 11. Main Function
        else if (question.equals("what is the main function")
                || question.equals("what is main function in c")
                || question.equals("explain the main function in c")
                || question.equals("describe the main function in c")
                || question.equals("what is the purpose of the main function in c")) {

            return "The main() function is the entry point of a C program. It is where the execution of the program begins. Every C program must have a main() function, and it is defined as int main() { ... }. The main() function can return an integer value to indicate the success or failure of the program's execution.";

        }

        // 12. Compiler and Interpreter
        else if (question.equals("what is the difference between a compiler and an interpreter")
                || question.equals("explain the difference between a compiler and an interpreter")
                || question.equals("describe the difference between a compiler and an interpreter")
                || question.equals("give me the difference between a compiler and an interpreter")) {

            return "A compiler translates the entire source code of a program into machine code before execution, while an interpreter translates and executes the source code line by line. Compilers generally produce faster executable programs, while interpreters are more flexible for testing and debugging.";

        }

        // 13. Recursion
        else if (question.equals("what is recursion")
                || question.equals("define recursion")
                || question.equals("explain recursion")
                || question.equals("what is recursion in c programming")
                || question.equals("explain recursion in c programming")
                || question.equals("describe recursion in c programming")
                || question.equals("what is the purpose of recursion in c programming")) {

            return "Recursion is a programming technique where a function calls itself to solve a problem. It is used to break down complex problems into simpler sub-problems. A recursive function must have a base case to terminate the recursion and prevent infinite loops.";

        }

        // 14. Pointer
        else if (question.equals("what is pointer")
                || question.equals("define pointer")
                || question.equals("explain pointer")
                || question.equals("what is a pointer in c programming")
                || question.equals("explain pointers in c programming")
                || question.equals("describe pointers in c programming")
                || question.equals("what is the purpose of pointers in c programming")) {

            return "A pointer is a variable that stores the memory address of another variable. Pointers are used for dynamic memory allocation, arrays, and functions. They allow for efficient manipulation of data and can be used to create complex data structures like linked lists and trees.";

        }

        // 15. Array
        else if (question.equals("what is array")
                || question.equals("define array")
                || question.equals("explain array")
                || question.equals("tell me about array")
                || question.equals("what is an array in c programming")
                || question.equals("explain arrays in c programming")
                || question.equals("describe arrays in c programming")
                || question.equals("what is the purpose of arrays in c programming")) {

            return "An array is a collection of elements of the same data type stored in contiguous memory locations. Arrays allow for efficient storage and access of multiple values using a single variable name with an index. They are commonly used for storing lists of data.";

        }

        // 16. Structure
        else if (question.equals("what is structure")
                || question.equals("define structure")
                || question.equals("explain structure")
                || question.equals("what is struct")
                || question.equals("what is a structure in c programming")
                || question.equals("explain structures in c programming")
                || question.equals("describe structures in c programming")
                || question.equals("what is the purpose of structures in c programming")) {

            return "A structure is a user-defined data type that groups different types of data together. It allows for the creation of complex data types that can represent real-world entities. Structures are defined using the struct keyword and can contain variables of different data types.";

        }

        // 17. Operators
        else if (question.equals("what are operators in c")
                || question.equals("explain operators in c")
                || question.equals("describe operators in c")
                || question.equals("give me an example of operators in c")
                || question.equals("what is the purpose of operators in c")) {

            return "Operators are symbols that perform operations on variables and values. C has several types of operators, including arithmetic operators (+, -, *, /, %), relational operators (==, !=, >, <, >=, <=), logical operators (&&, ||, !), bitwise operators (&, |, ^, ~, <<, >>), and assignment operators (=, +=, -=, *=, /=).";

        }

        // 18. Function
        else if (question.equals("what is function")
                || question.equals("define function")
                || question.equals("explain function")
                || question.equals("tell me about function")
                || question.equals("what is a function in c programming")
                || question.equals("explain functions in c programming")
                || question.equals("describe functions in c programming")
                || question.equals("what is the purpose of functions in c programming")) {

            return "A function is a block of code that performs a specific task. Functions allow for code reusability and modularity. They can take input parameters and return values. Functions are defined using the return type, function name, and parameter list.";

        }

        // 19. Header File
        else if (question.equals("what is header file")
                || question.equals("define header file")
                || question.equals("explain header file")
                || question.equals("what is a header file in c programming")
                || question.equals("explain header files in c programming")
                || question.equals("describe header files in c programming")
                || question.equals("what is the purpose of header files in c programming")) {

            return "A header file contains declarations of functions and macros that can be included in a C program using the #include directive. Header files provide access to standard library functions and allow for code organization and modularity.";

        }

        // 20. If Statement
        else if (question.equals("what is the if statement in c programming")
                || question.equals("explain the if statement in c programming")
                || question.equals("describe the if statement in c programming")
                || question.equals("give me an example of the if statement in c programming")
                || question.equals("what is the purpose of the if statement in c programming")) {

            return "The if statement is a conditional statement that allows the execution of a block of code based on whether a specified condition evaluates to true or false. If the condition is true, the code block inside the if statement is executed; otherwise, it is skipped.";

        }

        // 21. Switch Statement
        else if (question.equals("what is the switch statement in c programming")
                || question.equals("explain the switch statement in c programming")
                || question.equals("describe the switch statement in c programming")
                || question.equals("give me an example of the switch statement in c programming")
                || question.equals("what is the purpose of the switch statement in c programming")) {

            return "The switch statement is a control statement that allows the execution of one block of code among many based on the value of a variable or expression. It is often used as an alternative to multiple if-else statements. Each case in the switch statement corresponds to a possible value, and the code block for that case is executed when the value matches.";

        }

        // 22. Loop
        else if (question.equals("what is loop")
                || question.equals("define loop")
                || question.equals("explain loop")
                || question.equals("tell me about loop")
                || question.equals("what is a loop in c programming")
                || question.equals("explain loops in c programming")
                || question.equals("describe loops in c programming")
                || question.equals("what is the purpose of loops in c programming")) {

            return "A loop is a control structure that allows the repeated execution of a block of code as long as a specified condition is true. C supports several types of loops, including for loops, while loops, and do-while loops. Loops are used to perform repetitive tasks efficiently.";

        }

        // 23. For Loop
        else if (question.equals("what is for loop")
                || question.equals("define for loop")
                || question.equals("explain for loop")
                || question.equals("tell me about for loop")) {

            return "A for loop executes statements using initialization, condition and update.";

        }

        // 24. While Loop
        else if (question.equals("what is while loop")
                || question.equals("define while loop")
                || question.equals("explain while loop")) {

            return "A while loop executes statements as long as its condition is true.";

        }

        // 25. Break Statement
        else if (question.equals("what is break statement in c programming")
                || question.equals("explain break statement in c programming")
                || question.equals("describe break statement in c programming")
                || question.equals("give me an example of break statement in c programming")
                || question.equals("what is the purpose of break statement in c programming")) {

            return "The break statement immediately terminates the loop or switch statement.";

        }

        // 26. Types of Arrays
        else if (question.equals("what are the types of arrays")
                || question.equals("types of arrays")) {

            return "1. One-dimensional array\n"
                    + "2. Two-dimensional array\n"
                    + "3. Multidimensional array";

        }

        // 27. String
        else if (question.equals("what is string")
                || question.equals("define string")
                || question.equals("explain string")
                || question.equals("tell me about string")) {

            return "A string is a sequence of characters ending with a null character '\\0'.";

        }







        // Default Response
        else {

            return "Sorry, I don't know that answer yet. Please ask another C programming question.";

        }
    }
}
