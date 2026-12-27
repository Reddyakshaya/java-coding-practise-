# Day 12 – Class and Object in Java

## 1. Class

- A **class** is a blueprint or template used to create objects.
- It defines the variables and methods that objects can have.

**Example:**
```java
class Student {
    int age;
    String name;
}
```

## 2. Object

- An **object** is an instance of a class.
- Objects are created from a class using the `new` keyword.
- We can access object members using the **dot (`.`) operator**.

**Example:**
```java
class Student {
    int age;
    String name;

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Reddy";
        s1.age = 21;

        System.out.println(s1.name);
    }
}
```

**Output:**
```text
Reddy
```

## 3. Fields

- **Fields** are variables declared inside a class but outside methods and constructors.
- They represent the data or properties of an object.

**Example:**
```java
class Student {
    int age;
    String name;
}
```
- `int age` and `String name` are fields.

## 4. Methods

- **Methods** are blocks of code used to perform specific tasks.
- Methods define the behaviour of an object.

**Example:**
```java
class Student {
    String name;
    int age;

    void study() {
        System.out.println("I am studying");
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Reddy";
        s1.age = 24;

        s1.study();
        s1.display();
    }
}
```

**Output:**
```text
I am studying
Reddy
24
```

## 5. Constructors

- A **constructor** is a special block of code used to initialize objects.
- It has the same name as the class.
- It does not have a return type, not even `void`.
- It is called automatically when an object is created.

### 5.1 Default Constructor

- If we do not write any constructor, Java automatically provides a **default constructor**.
- It initializes fields with their default values.

**Example:**
```java
class Student {
    int age;
    String name;
}
```

### 5.2 No-Argument Constructor

- A **no-argument constructor** is a constructor that does not accept any parameters.
- We can initialize fields with our own values.

**Example:**
```java
class Student {
    int age;
    String name;

    Student() {
        name = "Reddy";
        age = 24;
    }
}
```

### 5.3 Parameterized Constructor

- A **parameterized constructor** accepts parameters.
- It allows us to initialize objects with different values.

**Example:**
```java
class Student {
    int age;
    String name;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

### 5.4 `this` Keyword

- The **`this` keyword** refers to the current object.
- It is used to distinguish instance variables from constructor or method parameters.

**Example:**
```java
this.name = name;
this.age = age;
```