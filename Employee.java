import java.util.*;
import java.util.stream.*;

// Employee Class
class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String toString() {
        return name + " | Age: " + age + " | Salary: " + salary;
    }
}

// Student Class
class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " : " + marks;
    }
}

// Product Class
class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}

public class CombinedStreamOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Employee> employees = Arrays.asList(
                new Employee("Umang", 24, 60000),
                new Employee("Amit", 28, 75000),
                new Employee("Neha", 22, 50000),
                new Employee("Rahul", 26, 70000)
        );

        List<Student> students = Arrays.asList(
                new Student("Umang", 85),
                new Student("Amit", 72),
                new Student("Neha", 90),
                new Student("Rahul", 67),
                new Student("Priya", 80)
        );

        List<Product> products = Arrays.asList(
                new Product("Laptop", 65000, "Electronics"),
                new Product("Mobile", 25000, "Electronics"),
                new Product("TV", 40000, "Electronics"),
                new Product("Bread", 40, "Groceries"),
                new Product("Milk", 50, "Groceries"),
                new Product("Rice", 900, "Groceries")
        );

        while (true) {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Sort Employees using Lambda");
            System.out.println("2. Filter & Sort Students using Streams");
            System.out.println("3. Product Stream Operations");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nSorted By Name:");
                    employees.stream()
                            .sorted((e1, e2) -> e1.name.compareTo(e2.name))
                            .forEach(System.out::println);

                    System.out.println("\nSorted By Age:");
                    employees.stream()
                            .sorted(Comparator.comparingInt(e -> e.age))
                            .forEach(System.out::println);

                    System.out.println("\nSorted By Salary Descending:");
                    employees.stream()
                            .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                            .forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("\nStudents scoring > 75 sorted by marks:");
                    students.stream()
                            .filter(s -> s.marks > 75)
                            .sorted(Comparator.comparingDouble(s -> s.marks))
                            .map(s -> s.name + " (" + s.marks + ")")
                            .forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("\nProducts Grouped by Category:");
                    Map<String, List<Product>> grouped = products.stream()
                            .collect(Collectors.groupingBy(p -> p.category));
                    grouped.forEach((cat, list) -> System.out.println(cat + ": " + list.size() + " products"));

                    System.out.println("\nMost Expensive Product Per Category:");
                    Map<String, Optional<Product>> maxExpensive = products.stream()
                            .collect(Collectors.groupingBy(
                                    p -> p.category,
                                    Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                            ));
                    maxExpensive.forEach((cat, p) ->
                            System.out.println(cat + " -> " + p.get().name + " - ₹" + p.get().price));

                    System.out.println("\nAverage Price of All Products:");
                    double avg = products.stream()
                            .collect(Collectors.averagingDouble(p -> p.price));
                    System.out.println("Average Price = ₹" + avg);
                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
