# Spring Data JPA - Finder Methods 🚀

This repository demonstrates the implementation of Finder Methods in Spring Data JPA using Spring Boot.

It covers automatic query generation based on method naming conventions provided by JpaRepository.

---

## 📂 Project Structure

Spring_Data_Finder_Ex-1  
Spring_Data_Finder_Ex-2  
Spring_Data_Finder_Ex-3  
Spring_Data_Finder_Ex-4  
Spring_Data_Finder_Ex-5  

Each example focuses on different types of finder methods.

---

## 🛠️ Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL / H2 Database
- Maven

---

## 📌 Concepts Covered

✔ Basic Finder Methods  
✔ findByFieldName()  
✔ findByFieldNameAndCondition()  
✔ findByFieldNameOrCondition()  
✔ findByFieldBetween()  
✔ findByFieldLike()  
✔ findByFieldGreaterThan()  
✔ findByFieldLessThan()  
✔ Sorting and Pagination  
✔ Derived Query Methods  

---

## 💡 What Are Finder Methods?

Finder Methods are special methods in Spring Data JPA where queries are automatically generated from method names.

### Example:

```java
List<User> findByName(String name);
List<User> findByAgeGreaterThan(int age);
List<User> findBySalaryBetween(double min, double max);
