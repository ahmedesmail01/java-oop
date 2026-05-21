# 🚀 Start Learning Java!

Welcome to your Java learning project. This directory has been initialized with a starter program to help you get running instantly.

---

## 🛠️ Recommended IDE Extensions

If you are using **Visual Studio Code**, you should install the official **Extension Pack for Java** by Microsoft. It includes everything you need for editing, running, debugging, and testing Java code:

1. **Extension Pack for Java** (Identifier: `vscjava.vscode-java-pack`)
   - This pack installs support for Java language parsing, debugging, test runner, Maven project support, and more.
2. *(Optional)* **Spring Boot Extension Pack** (Identifier: `vmware.vscode-spring-boot-tooling`)
   - Useful later on if you want to build web services or backend applications.

To install it:
* Press `Cmd + Shift + X` (Mac) or `Ctrl + Shift + X` (Windows/Linux) to open the Extensions tab.
* Search for **Extension Pack for Java**.
* Click **Install**.

---

## 🏃 How to Run the Code

Since you have JDK installed, you have two primary ways to run Java code.

### Option 1: Using the IDE (Recommended)
1. Open the file `Main.java` in your IDE.
2. In VS Code, you will see a small **Run | Debug** button above the `public static void main(String[] args)` line.
3. Click **Run**. The output will appear in your Terminal window.

### Option 2: Using the Command Line
Open your terminal inside this directory (`/Users/nsacomputer/learn-java`) and run:

```bash
# Compile the Java file (this generates Main.class)
javac Main.java

# Run the compiled bytecode class
java Main
```

*Note: In modern Java versions (Java 11+), you can also run a single-file Java program without compiling it first:*
```bash
java Main.java
```

---

## 📖 Code Walkthrough

Let's dissect the code in [Main.java](file:///Users/nsacomputer/learn-java/Main.java):

1. **Class Declaration**: `public class Main`
   * Every line of executable code in Java must be inside a class.
   * The class name must exactly match the filename (`Main` matches `Main.java`).
2. **Main Method**: `public static void main(String[] args)`
   * This is the starting point (entry point) of the application. The program always starts execution here.
3. **Printing to Console**: `System.out.println(...)`
   * Prints the given text to the output window, followed by a new line.
4. **Variables**: `String`, `int`, `double`, `boolean`
   * Java is a **strongly typed** language, meaning you must declare the type of data a variable will hold.
5. **Methods**: `public static int addNumbers(int a, int b)`
   * Functions in Java are called methods. They define reusable blocks of logic.
