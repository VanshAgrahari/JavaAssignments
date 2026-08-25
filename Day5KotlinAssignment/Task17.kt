package com.example.myapplication.Day5KotlinAssignment
//# 🔵 PART 4 — Real-World Collection Processing
//
//**Estimated time: 45 minutes**
//
//Use:
//
//```kotlin

data class Worker(
    val id: Int,
    val name: String,
    val age: Int,
    val salary: Int,
    val department: String,
    val skills: List<String>,
    val isActive: Boolean
)

//```
//
//Create at least 10 employees across:
//
//- Android
//- Backend
//- iOS
//- QA
//- DevOps
//
//---
//
//## Problem 17 — Active Employees
//
//Find all active employees.
//
//**Use:** `filter`

fun main()
{
    //Create at least 10 employees across:
//
//- Android
//- Backend
//- iOS
//- QA
//- DevOps

    val employees = listOf(
        Worker(100, "Vishal", 25, 80000, "Android", listOf("Java", "Kotlin", "Android"), true),
        Worker(101, "Rahul", 28, 55000, "Backend", listOf("Java", "Spring", "SQL"), true),
        Worker(102, "Amit", 30, 65000, "Backend", listOf("Kotlin", "Spring Boot", "MySQL"), true),
        Worker(103, "Priya", 24, 38000, "Android", listOf("Kotlin", "Android", "Jetpack Compose"), true),
        Worker(104, "Neha", 27, 50000, "iOS", listOf("Swift", "SwiftUI", "Xcode"), true),
        Worker(105, "Rohit", 32, 75000, "DevOps", listOf("JavaScript", "React", "TypeScript"), true),
        Worker(106, "Ankit", 26, 45000, "Android", listOf("Kotlin", "Android", "Firebase"), false),
        Worker(107, "Sneha", 29, 60000, "QA", listOf("Selenium", "Java", "Appium"), true),
        Worker(108, "Karan", 31, 70000, "DevOps", listOf("Docker", "AWS", "Jenkins"), true),
        Worker(109, "Pooja", 23, 35000, "Android", listOf("Java", "Kotlin", "XML"), false)
    )

    //## Problem 17 — Active Employees
//Find all active employees.
    val activeEmployees=employees.filter { it.isActive==true }
    println("Active employees are..............................................................................................................")
    activeEmployees.forEach {
        println(it)
    }
//
//    ## Problem 18 — Android Employees
//    Find all employees working in the Android department.
    println("Android employees are.................................................................................................................")
    val androidEmployees=employees.filter { it.department=="Android" }
    androidEmployees.forEach {
        println(it)
    }

//    ## Problem 19 — High Salary Employees
//    Find employees whose salary is greater than ₹60,000 and return only their names.
//    **Use:** `filter + map`

    println("employees name with sallary greater than 60000...........................................................................")
    val highSalaryName=employees.filter { it.salary>60000 }.map{it.name}
    highSalaryName.forEach {
        print("$it ")
    }
    println()

//    ## Problem 20 — Senior Employees
//    Find employees whose age is greater than 30.
//    Then sort them by salary

    val thirtyplusemployee=employees.filter { it.age>30 }.sortedBy { it.salary }
    println("employees with age>30 and salary in ascending order are.........................................................................")
    thirtyplusemployee.forEach {
        print("$it ")
    }

//    Problem 21
//    Create a list containing only employee names.
//
//    **Use:** `map`

    println("Name of all employees .........................................................................................................")
    val names=employees.map { it.name }
    names.forEach {
        print("$it ")
    }
    println()


//    ## Problem 22 — Unique Skills
//
//    Each employee has multiple skills.
//
//    Example:
//
//    ```
//    Rahul → Kotlin, Android, Java
//    Amit → Java, Spring Boot, SQL
//    Priya → Kotlin, Android, SQL
//    ```
//
//    Create a list of all unique skills.
//
//    **Expected concepts:**
//
//    - `flatMap`
//    - `distinct`

    println("All skills are .......................................................................................................................")
    val uniqueSkills=employees.flatMap { it.skills }.distinct()
    uniqueSkills.forEach {
        print("$it ")
    }

    println()

//    ## Problem 23 — Department-wise Employees
//
//    Group employees by department.
//
//    **Use:** `groupBy`
//
//    Expected concept:
//
//    ```
//    Android → [Rahul, Priya]
//    Backend → [Amit, Ravi]
//    QA → [Neha]
//    ```

    println("Department wise employee.........................................................................................................")
    val departmentWiseEmployee=employees.groupBy { it.department }
//    println(departmentWiseEmployee)

    departmentWiseEmployee.forEach { department, employee ->
       println("$department: ${employee.map { it.name }}")
    }

//    ## Problem 24 — Department Employee Count
//    Using the grouped data, find the number of employees in each department.
//    Example:```
//    Android → 3
//    Backend → 2
//    QA → 2
//    DevOps → 1
//    iOS → 2

    println("department wise count of employees................................................................................................")
    departmentWiseEmployee.forEach { dept, employeeList ->
        println("$dept: ${employeeList.count()}")
    }


//    ## Problem 25 — Highest Paid Employee
//    Find the employee with the highest salary.
//    **Explore:** `maxByOrNull`

    println("highest paid employee......................................................................................................")
    val highestPaid = employees.maxByOrNull { it.salary }
    println(highestPaid)



//    ## Problem 26 — Lowest Paid Employee
//
//    Find the employee with the lowest salary.
//
//    **Explore:** `minByOrNull`

    println("Lowest paid employee.........................................................................................................")
    val lowestPaid=employees.minByOrNull { it.salary }
    println(lowestPaid)

//    ## Problem 27 — Average Salary
//
//    Calculate the average salary of all employees.
//
//    **Explore:** `average`


    println("Avg sallary of all employees.......................................................................................................")
    val avgSalary=employees.map { it.salary }.average()
    println(avgSalary)


//    ## Problem 28 — Total Salary
//
//    Calculate the total salary paid to all employees.
//
//    **Explore:** `sumOf`

    println("Total sallary of all employees......................................................................................................")
    val sum=employees.sumOf { it.salary }
    println(sum)


//    ## Problem 29 — Department-wise Salary
//    Calculate total salary for each department.
//    groupBy
//    +
//    sumOf
//    ```
//
//    Expected:
//
//    ```
//    Android → ₹2,40,000
//    Backend → ₹3,10,000
//    QA → ₹1,50,000

    println("Department wise Salary")
    val deptWise =employees.groupBy { it.department }
    deptWise.forEach { dept, workers ->
        println("$dept: ${workers.sumOf { it.salary }}")
    }

//    ## Problem 30 — `associateBy`
//    Convert the employee list into:`
//    Employee ID → Employee
//    Use:
//    ```kotlin
//    val employeeMap = employees.associateBy {
//        it.id
//    }
//    Then retrieve employee `103` directly from the map.

    println("Associated By changes to map.....................................................................................................................")
    val employeemap=employees.associateBy { it.id }
    println(employeemap[103])

//    ## Problem 31 — Search by Multiple Conditions
//    Find employees who:
//    department = Android
//    AND
//    salary > 60000
//    AND
//    isActive = true

//    Return only their names.
//    Try solving this using a single collection chain.

    println("Search by Multiple Conditions......................................................................................................")
    val particularlist=employees.filter { it.department=="Android" && it.salary>60000 && it.isActive==true }.map { it.name }
    println(particularlist)

//    ## Problem 32 — Top 3 Employees
//
//    Find the top 3 highest-paid employees.
//
//    **Explore:**
//
//    - `sortedByDescending`
//    - `take`

    println("Top 3 highest paid employee.................................................................................... ")
    val highestPaidEmployee =employees.sortedByDescending { it.salary }.take(3)
    highestPaidEmployee.forEach {
        println(it)
    }








}