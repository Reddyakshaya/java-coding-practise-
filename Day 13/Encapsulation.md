# Day 13 – Encapsulation

## 1. Encapsulation
- **Encapsulation** is the process of wrapping data (variables) and methods (functions) into a single class.
- It protects data from direct access by using access modifiers.

## 2. Access Modifiers
- Java has four access modifiers:
  1. **Private**
  2. **Public**
  3. **Protected**
  4. **Default**

### 2.1 Private
- **Private** members can be accessed only within the same class.
- They cannot be accessed directly from subclasses or other packages.

**Example:**
```java
class Student {
    private int age = 20;

    public void display() {
        System.out.println(age);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();

        // System.out.println(s.age); // Error: private access
    }
}
```

### 2.2 Public
- **Public** members can be accessed from any class and package.
- They can also be accessed through objects.

**Example:**
```java
class Student {
    public int age = 20;

    public void display() {
        System.out.println(age);
    }

    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.age);
        s.display();
    }
}
```

### 2.3 Protected
- **Protected** members can be accessed within the same package.
- They can also be accessed by subclasses in other packages through inheritance.

**Example:**
```java
class Animal {
    protected void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    public void display() {
        sound();
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}
```

### 2.4 Default
- **Default** access is used when no access modifier is specified.
- Members can be accessed only within the same package.
- Default is not the same as private.

**Example:**
```java
class Student {
    int age = 20; // Default access
}
```

## 3. Getter and Setter Methods

### 3.1 Getter Method
- A **getter** method is used to access or retrieve the value of a private variable.
- It usually starts with `get`.

### 3.2 Setter Method
- A **setter** method is used to set or modify the value of a private variable.
- It usually starts with `set`.

**Example:**
```java
class Age {
    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

class Main {
    public static void main(String[] args) {
        Age a = new Age();

        a.setAge(21);
        System.out.println(a.getAge());
    }
}
```

## 4. Important Points
- **Private:** Accessible only within the same class.
- **Public:** Accessible from anywhere.
- **Protected:** Accessible within the same package and through inheritance across packages.
- **Default:** Accessible only within the same package.
- **Getter:** Retrieves a value.
- **Setter:** Modifies a value.
- **Encapsulation:** Protects data and provides controlled access.