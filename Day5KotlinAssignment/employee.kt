package com.example.myapplication.Day5KotlinAssignment

fun List<employee>.activeEmployees():List<employee>
{
    return this.filter { it.isActive==true }

}

fun List<employee>.fromDepartment(dept:String): List<employee>
{
    return this.filter { it.department ==dept}
}

data class employee
    (val id: Int,
     val name: String,
     val age: Int,
     val salary: Int,
     val department: String,
     val skills: List<String>,
     val isActive: Boolean)
fun displayAllEmployees( employees:List<employee>)
{

    println("Display all employees..............................................................................................................")
    println()
    //## Required Feature 1 — Display All Employees
//ID | Name | Department | Salary | Active
    employees.forEach {
        println("${it.id} | ${it.name} | ${it.department} | ${it.salary} | ${it.isActive}")
    }
}
fun displayActiveEmployees(employees: List<employee>)
{
    println("For active employees................................................................................................................")
    println()
    //    ## Required Feature 2 — Display Active Employees
    //
    //Show only active employees.
    //
    val activeEmployees= employees.filter { it.isActive==true }
    activeEmployees.forEach {
        println("${it.id} | ${it.name} | ${it.department} | ${it.salary} | ${it.isActive}")
    }
}

fun searchEmployee(id:Int,employees:List<employee>)
{
    println("search employee with id=$id.........................................................................................................")
    println()
    val searchEmployees= employees.filter { it.id==id }
    if(searchEmployees.size==0)
    {
        println("this id does not exist")
    }
    else
    {
        searchEmployees.forEach {
            println("${it.id} | ${it.name} | ${it.department} | ${it.salary} | ${it.isActive}")
        }
    }

}

fun departmentFilter(dept:String,employees: List<employee>)
{
    //## Required Feature 4 — Department Filter
    //
    //Ask:
    //
    //```
    //Enter department:
    //```
    //
    //Display employees belonging to that department.
    println("department filter $dept.....................................................................................................................")
    println()
    val deptfilter=employees.filter { it.department==dept }
    deptfilter.forEach {
        println("${it.id} | ${it.name} | ${it.department} | ${it.salary} | ${it.isActive}")
    }
}

fun sallarygreaterthan(amount:Int,employees:List<employee>)
{
    println("Sallary greater than $amount ....................................................................................................")
    println()
    val salaryfilter=employees.filter { it.salary>=amount }
    salaryfilter.forEach {
        println("${it.id} | ${it.name} | ${it.department} | ${it.salary} | ${it.isActive}")
    }

}

fun fiveHighestPaidEmployee(employees:List<employee>)
{
    //## Required Feature 6 — Top 5 Highest Paid Employees
    //
    //Display the top five employees based on salary.
    println("five highest paid employees.............................................................................................................")
    println()
    val requireEmployee=employees.sortedByDescending { it.salary }.take(5)
    requireEmployee.forEach {
        println("${it.id} | ${it.name} | ${it.department} | ${it.salary} | ${it.isActive}")
    }
}

fun departmentstatistics(employees: List<employee>)
{
    println("Department Statistics.....................................................................................................................")
    //## Required Feature 7 — Department Statistics
    //
    //Display:
    //
    //```
    //Android
    //Employees: 4
    //Average Salary: 75000
    //Highest Salary: 95000
    //
    //Backend
    //Employees: 3
    //Average Salary: 82000
    //Highest Salary: 100000
    //```

    val groupByDept=employees.groupBy { it.department }
    groupByDept.forEach { dept, deptList ->
        println("$dept")
        println("Employees: ${deptList.size}")
        println("Highest salary: ${deptList.map { it.salary }.max()}")
        println("Average Salary: ${deptList.map { it.salary }.average()}")
        println()
    }
}
fun displayAllSkills(employees: List<employee>)
{
    //## Required Feature 8 — Skills Report
    //
    //Display all unique skills used by employees.
    println("Unique skills are........................................................................................................................")
    val skills=employees.flatMap { it.skills }.distinct()
    skills.forEach {
        print("$it ")
    }
    println()
}

//## Data Model
//
//```kotlin
//data class Employee(
//    val id: Int,
//    val name: String,
//    val age: Int,
//    val salary: Int,
//    val department: String,
//    val skills: List<String>,
//    val isActive: Boolean
//)
//```
fun mostfrequentSkill(employees: List<employee>)
{
    println("most frequent skill is.............................................................................................................")
    val data =employees.flatMap { it.skills }.groupBy {it}
//    println(data)
    var fskill:String?=null;
    var count=0;
    data.forEach { skill, skilllist ->
        if(skilllist.size>count)
        {
            count=skilllist.size
            fskill=skill
        }
    }
    println(fskill)
}
fun employeePromotionList(employees: List<employee>)
{
    //## Required Feature 10 — Employee Promotion List
//
//Find employees satisfying:
//
//```
//age > 28
//AND
//salary > 70000
//AND
//isActive == true
//```
//

    println("employee promotion list...............................................................................................................")
    val promotionList=employees.filter { it.age>28 && it.salary>70000 && it.isActive==true }
    promotionList.forEach {
        println(" ${it.name}")
    }

}



fun main()
{
    //Create at least **15 employees** across at least **5 departments**.
    val employees = listOf(
        employee(1, "Rahul", 28, 70000, "Android", listOf("Kotlin", "Android"), true),
        employee(2, "Priya", 26, 65000, "Android", listOf("Kotlin", "Jetpack"), true),
        employee(3, "Amit", 32, 90000, "Backend", listOf("Java", "Spring"), true),
        employee(4, "Ravi", 29, 85000, "Backend", listOf("Kotlin", "Spring Boot"), true),
        employee(5, "Neha", 27, 60000, "QA", listOf("Selenium", "Testing"), true),

        employee(6, "Karan", 35, 95000, "Backend", listOf("Java", "Microservices"), false),
        employee(7, "Sneha", 30, 75000, "QA", listOf("Selenium", "Appium"), true),
        employee(8, "Vikas", 31, 80000, "DevOps", listOf("Docker", "AWS"), true),
        employee(9, "Anjali", 25, 70000, "DevOps", listOf("AWS", "Jenkins"), true),
        employee(10, "Rohit", 34, 100000, "Frontend", listOf("React", "JavaScript"), true),

        employee(11, "Pooja", 29, 78000, "Frontend", listOf("React", "TypeScript"), false),
        employee(12, "Arjun", 27, 72000, "Android", listOf("Kotlin", "Compose"), true),
        employee(13, "Meera", 33, 88000, "Frontend", listOf("Angular", "TypeScript"), true),
        employee(14, "Suresh", 36, 110000, "DevOps", listOf("AWS", "Kubernetes"), true),
        employee(15, "Divya", 28, 68000, "QA", listOf("Cypress", "Testing"), true)
    )

    displayAllEmployees(employees)
    displayActiveEmployees(employees)
    searchEmployee(10,employees)
    departmentFilter("Frontend", employees)
    sallarygreaterthan(40000,employees)
    fiveHighestPaidEmployee(employees)
    displayAllSkills(employees)
    mostfrequentSkill(employees)
    employeePromotionList(employees)
    departmentstatistics(employees)
    //extension function
    println(employees.activeEmployees())
    println(employees.fromDepartment("Android"))


}


//

//
//---
//

//```
//
//---
//
//## Required Feature 2 — Display Active Employees
//
//Show only active employees.
//
//---
//
//## Required Feature 3 — Search Employee
//
//Ask for an employee ID and find the employee.
//
//Example:
//
//```
//Enter employee ID: 105
//
//Employee Found:
//Name: Rahul
//Department: Android
//Salary: 75000
//```
//
//Handle employee-not-found safely.
//
//---
//
//## Required Feature 4 — Department Filter
//
//Ask:
//
//```
//Enter department:
//```
//
//Display employees belonging to that department.
//
//---
//
//## Required Feature 5 — Salary Filter
//
//Ask:
//
//```
//Enter minimum salary:
//```
//
//Display employees whose salary is greater than the given amount.
//
//---
//
//## Required Feature 6 — Top 5 Highest Paid Employees
//
//Display the top five employees based on salary.
//
//---
//
//## Required Feature 7 — Department Statistics
//
//Display:
//
//```
//Android
//Employees: 4
//Average Salary: 75000
//Highest Salary: 95000
//
//Backend
//Employees: 3
//Average Salary: 82000
//Highest Salary: 100000
//```
//
//---
//
//## Required Feature 8 — Skills Report
//
//Display all unique skills used by employees.
//
//Example:
//
//```
//Kotlin
//Java
//Android
//Spring Boot
//SQL
//Docker
//Kubernetes
//```
//
//---
//
//## Required Feature 9 — Most Common Skill
//
//Find the skill that appears most frequently.
//
//**Hint:**
//
//```kotlin
//flatMap
//groupingBy
//eachCount
//maxByOrNull
//```
//
//---
//
//## Required Feature 10 — Employee Promotion List
//
//Find employees satisfying:
//
//```
//age > 28
//AND
//salary > 70000
//AND
//isActive == true
//```
//
//Display their names.