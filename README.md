# ☕ Java Exception Handling

A complete collection of Java Exception Handling programs and concepts with examples, created for learning Core Java and interview preparation.

---

## 📌 About This Repository

This repository contains beginner to intermediate level Java Exception Handling examples covering:

- Exception Hierarchy
- try-catch
- Multiple catch blocks
- finally block
- throw keyword
- throws keyword
- Throwable class
- Checked Exceptions
- Unchecked Exceptions
- Custom Exceptions
- Exception Propagation
- Runtime Errors
- Compile-Time Errors

The project is created using **Java** and **IntelliJ IDEA**.

---

# 📚 Topics Covered

## 🔹 Exception Basics
- What is Exception
- What is Error
- Difference between Exception and Error
- Exception Hierarchy

---

## 🔹 try-catch
```java
try {
    int x = 10 / 0;
}
catch(ArithmeticException e) {
    System.out.println("Cannot divide by zero");
}
```

---

## 🔹 Multiple Catch Blocks
```java
catch(ArithmeticException e) {

}
catch(Exception e) {

}
```

---

## 🔹 finally Block
```java
finally {
    System.out.println("Always executes");
}
```

---

## 🔹 throw Keyword
```java
throw new ArithmeticException("Invalid Operation");
```

---

## 🔹 throws Keyword
```java
void test() throws IOException {

}
```

---

## 🔹 Custom Exception
```java
class InvalidAgeException extends Exception {

}
```

---

# 🧠 Exception Hierarchy

```text
Object
   │
Throwable
   ├── Exception
   │      ├── Checked Exceptions
   │      └── Unchecked Exceptions
   │
   └── Error
```

---

# 📂 Project Structure

```text
Java-Exception-Handling/
│
├── src/
│    └── exceptionhandling/
│          ├── trycatch/
│          ├── multiplecatch/
│          ├── finallyblock/
│          ├── throwkeyword/
│          ├── throwskeyword/
│          ├── throwable/
│          ├── checkedexception/
│          ├── uncheckedexception/
│          └── customexception/
│
├── README.md
└── .gitignore
```

---

# 🚀 Technologies Used

- Java
- IntelliJ IDEA
- Git
- GitHub

---

# ▶️ How to Run

## 1️⃣ Clone Repository

```bash
git clone https://github.com/meyogesh-chandra/Java-Exception-Handling.git
```

---

## 2️⃣ Open in IntelliJ IDEA

- Open IntelliJ IDEA
- Click **Open**
- Select project folder

---

## 3️⃣ Run Program

- Right Click on Java File
- Click **Run**

OR

- Click ▶ button beside `main()` method

---

# 💡 Sample Output

```text
Cannot divide by zero
Program continues successfully
```

---

# 📖 Learning Outcomes

After completing this repository, you will understand:

✅ How exceptions work in Java  
✅ Difference between checked and unchecked exceptions  
✅ How JVM handles exceptions  
✅ How to create custom exceptions  
✅ Best practices for exception handling  
✅ Interview-based exception handling concepts

---

# 🔥 Interview Important Concepts

- Difference between `throw` and `throws`
- Difference between Exception and Error
- Checked vs Unchecked Exception
- Throwable class
- Exception propagation
- Multiple catch block rules
- finally block behavior
- Custom exception creation

---

# 👨‍💻 Author

## Yogesh Chandra Mishra

Passionate Java Developer learning:
- Core Java
- DSA
- Spring Boot
- Backend Development

---

# 🌟 Support

If you found this repository useful:

⭐ Star this repository  
🍴 Fork this repository  
📌 Share with others learning Java

---

# 🔗 Repository Link

https://github.com/meyogesh-chandra/Java-Exception-Handling
