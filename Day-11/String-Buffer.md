# Day 11 – Java Strings

## 1. String

- **String** is an immutable object in Java.
- Immutable means its original value cannot be changed after creation.
- When we perform operations like concatenation, a new String object is created.

### Example

```java
class StringExample {
    public static void main(String[] args) {
        String s = "Hello";
        s.concat(" World");
        System.out.println(s);
    }
}
```

**Output:**
```text
Hello
```

- The original String remains unchanged because Strings are immutable.

### Creating a New String Object

```java
class StringExample {
    public static void main(String[] args) {
        String s1 = "Hello";
        s1 = s1.concat(" World");
        System.out.println(s1);
    }
}
```

**Output:**
```text
Hello World
```

- Here, `concat()` creates a new String object, and `s1` refers to it.

---

## 2. StringBuilder

- **StringBuilder** is mutable, which means its content can be changed.
- It is **not synchronized**, so it is not thread-safe.
- It is generally preferred when frequent String modifications are required in a single-threaded environment.

### Example

```java
class StringBuilderExample {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println(sb);
    }
}
```

**Output:**
```text
Hello World
```

---

## 3. Common StringBuilder Methods

### 1. append()

- Used to add or concatenate text at the end of a StringBuilder.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
System.out.println(sb);
```

**Output:** `Hello World`

### 2. delete()

- Used to delete characters within a specified range.
- The ending index is excluded.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.delete(2, 4);
System.out.println(sb);
```

**Output:** `Heo`

### 3. deleteCharAt()

- Used to delete a character at a specified index.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.deleteCharAt(2);
System.out.println(sb);
```

**Output:** `Helo`

### 4. insert()

- Used to insert a character or text at a specified index.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.insert(2, "Java");
System.out.println(sb);
```

**Output:** `HeJavallo`

### 5. reverse()

- Used to reverse the characters in a StringBuilder.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.reverse();
System.out.println(sb);
```

**Output:** `olleH`

### 6. replace()

- Used to replace characters within a specified range with new text.
- The ending index is excluded.

```java
StringBuilder sb = new StringBuilder("Hello World");
sb.replace(6, 11, "Java");
System.out.println(sb);
```

**Output:** `Hello Java`

### 7. charAt()

- Used to retrieve a character at a specified index.

```java
StringBuilder sb = new StringBuilder("Hello");
System.out.println(sb.charAt(2));
```

**Output:** `l`

### 8. length()

- Used to find the number of characters in a StringBuilder.

```java
StringBuilder sb = new StringBuilder("Hello");
System.out.println(sb.length());
```

**Output:** `5`

### 9. capacity()

- Used to find the current storage capacity of a StringBuilder.
- Default capacity is **16** when created without an initial capacity.
- When initialized with a String, capacity is 16 plus the String's length.

```java
StringBuilder sb = new StringBuilder("Hello");
System.out.println(sb.capacity());
```

**Output:** `21`

### 10. setCharAt()

- Used to replace a character at a specified index.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.setCharAt(2, 'w');
System.out.println(sb);
```

**Output:** `Hewlo`

---

## 4. StringBuffer

- **StringBuffer** is mutable, which means its content can be modified.
- It is **synchronized**, making its methods thread-safe.
- It is useful when multiple threads need to modify the same StringBuffer object safely.

### Example

```java
class StringBufferExample {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        System.out.println(sb);
    }
}
```

**Output:**
```text
Hello World
```

---

## 5. String Pool

- **String Pool** is a special area in the Java heap memory.
- It stores and reuses String literals to reduce memory usage.
- When two String variables have the same literal, they can refer to the same pooled object.

### Example

```java
class StringPoolExample {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";

        if (s1 == s2) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}
```

**Output:**
```text
Equal
```

- `==` compares object references when used with objects.
- `equals()` compares the actual content of Strings.

### Difference Between == and equals()

| `==` | `equals()` |
|---|---|
| Compares object references. | Compares String content. |
| Checks whether references point to the same object. | Checks whether the text is equal. |

### Example Using equals()

```java
class StringEqualsExample {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";

        if (s1.equals(s2)) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}
```

**Output:**
```text
Equal
```

---

## 6. intern()

- `intern()` is used to get the pooled reference of a String.
- If an equivalent String exists in the String Pool, it returns that reference.
- Otherwise, it adds the String to the pool and returns its reference.

### Example

```java
class InternExample {
    public static void main(String[] args) {
        String s1 = "java";
        String s2 = new String("java");
        String s3 = s2.intern();

        System.out.println(s3 == s1);
    }
}
```

**Output:**
```text
true
```

- `s1` refers to the pooled String.
- `s2` creates a separate String object.
- `s3` gets the pooled reference using `intern()`.
- Therefore, `s3 == s1` returns `true`.

---

## 7. Quick Revision

- **String:** Immutable.
- **StringBuilder:** Mutable and not synchronized.
- **StringBuffer:** Mutable and synchronized.
- **String Pool:** Stores and reuses String literals.
- **==:** Compares object references.
- **equals():** Compares String content.
- **intern():** Returns the pooled String reference.