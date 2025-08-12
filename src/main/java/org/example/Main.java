package org.example;

import java.lang.Math;

// --- Exercise 1: Basic Inheritance: The extends Keyword ---
// Parent class
class Vehicle {
    protected String brand = "Generic Vehicle";

    public void honk() {
        System.out.println("Tuut, tuut!");
    }
}

// Child class
class Car extends Vehicle {
    private String modelName = "Mustang";

    public void display() {
        System.out.println("I am a " + brand + " " + modelName);
    }
}

// Mini Challenge 1: Create Bicycle class
class Bicycle extends Vehicle {
    public void ringBell() {
        System.out.println("Ring ring!");
    }
}

// --- Exercise 2: Abstract Classes: Defining a Template ---
// Abstract parent class
abstract class Shape {
    // Abstract method (does not have a body)
    public abstract double area();

    // Concrete method
    public String display() {
        return "The area is: " + area();
    }
}

// Concrete subclass
class Circle extends Shape {
    private double radius = 5.0;

    // Provide implementation for the abstract method
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

// Concrete subclass
class Rectangle extends Shape {
    private double length = 4.0;
    private double width = 6.0;

    // Provide implementation for the abstract method
    @Override
    public double area() {
        return length * width;
    }
}

// Mini Challenge 2: Create Animal abstract class and Dog concrete class
abstract class Animal {
    public void breathe() {
        System.out.println("Inhale... Exhale...");
    }
    public abstract void makeSound();
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}

// --- Exercise 3: Method Overriding: Providing a New Implementation ---
class Editor {
    public void openFile() {
        System.out.println("Opening a generic file.");
    }
}

class CodeEditor extends Editor {
    @Override
    public void openFile() {
        System.out.println("Applying syntax highlighting...");
        super.openFile(); // Call the parent method
    }
}

// Mini Challenge 3: Create GameCharacter and ArmoredCharacter
class GameCharacter {
    protected int health;

    public GameCharacter(int initialHealth) {
        this.health = initialHealth;
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        System.out.println("Regular character takes " + amount + " damage. New health: " + this.health);
    }
}

class ArmoredCharacter extends GameCharacter {
    public ArmoredCharacter(int initialHealth) {
        super(initialHealth);
    }

    @Override
    public void takeDamage(int amount) {
        int halfDamage = amount / 2;
        System.out.println("Armored character takes " + halfDamage + " damage. (Original damage: " + amount + ")");
        super.takeDamage(halfDamage); // Apply the halved
    }
}

// --- Exercise 4: Inheriting Variables & Access Rules (Fixed Code) ---
// Parent class
class BankAccount {
    protected double balance;

    public BankAccount(double startingBalance) {
        this.balance = startingBalance;
    }

    public double getBalance() {
        return this.balance;
    }
}

// Child class
class CheckingAccount extends BankAccount {
    private double fee = 5.0;

    public CheckingAccount(double startingBalance) {
        super(startingBalance);
    }

    public void deductMonthlyFee() {
        balance = balance - fee;
        System.out.println("Fee deducted. New balance: " + balance);
    }
}

// Main class to run all challenges
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Lab: The Power of Inheritance ---");

        // --- 1. Basic Inheritance: Lab Example ---
        System.out.println("\n--- 1. Basic Inheritance ---");
        Car myCar = new Car();
        myCar.honk();
        myCar.display();

        // --- 1. Basic Inheritance: Mini Challenge Execution ---
        System.out.println("\n--- 1. Basic Inheritance: Mini Challenge Output ---");
        System.out.println("Sample Output:");
        Bicycle myBicycle = new Bicycle();
        System.out.print("Bicycle says: ");
        myBicycle.honk();
        System.out.print("Bicycle says: ");
        myBicycle.ringBell();

        // --- 2. Abstract Classes: Lab Example ---
        System.out.println("\n--- 2. Abstract Classes ---");
        Circle myCircle = new Circle();
        System.out.println(myCircle.display());
        Rectangle myRectangle = new Rectangle();
        System.out.println(myRectangle.display());

        // --- 2. Abstract Classes: Mini Challenge Execution ---
        System.out.println("\n--- 2. Abstract Classes: Mini Challenge Output ---");
        System.out.println("Sample Output:");
        Dog myDog = new Dog();
        myDog.breathe();
        myDog.makeSound();

        // --- 3. Method Overriding: Lab Example ---
        System.out.println("\n--- 3. Method Overriding ---");
        Editor myEditor = new Editor();
        CodeEditor myCodeEditor = new CodeEditor();
        Editor polyEditor = new CodeEditor(); // Polymorphism

        System.out.println("--- Regular Editor ---");
        myEditor.openFile();

        System.out.println("\n--- Code Editor ---");
        myCodeEditor.openFile();

        System.out.println("\n--- Polymorphic Editor ---");
        polyEditor.openFile();

        // --- 3. Method Overriding: Mini Challenge Execution ---
        System.out.println("\n--- 3. Method Overriding: Mini Challenge Output ---");
        System.out.println("Sample Output:");
        GameCharacter regularChar = new GameCharacter(100);
        ArmoredCharacter armoredChar = new ArmoredCharacter(100);

        regularChar.takeDamage(100);
        armoredChar.takeDamage(100);

        // --- 4. Inheriting Variables & Access Rules: Mini Challenge (Fixed Code) Execution ---
        System.out.println("\n--- 4. Inheriting Variables & Access Rules: Mini Challenge (Fixed Code) Output ---");
        System.out.println("Sample Output (of the fixed code):");
        CheckingAccount myChecking = new CheckingAccount(100.0);
        myChecking.deductMonthlyFee();
    }
}