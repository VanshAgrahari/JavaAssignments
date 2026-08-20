package com.example.myapplication.Day3KotlinAssignment
//### Employee Management System

//Create a Kotlin console application that can:
//
//1. Add employees
//2. Remove employees
//3. Search employee by ID
//4. Display all employees
//5. Find the highest-paid employee
//6. Find average salary
//7. Filter employees by department
//8. Sort employees by salary
//9. Handle invalid employee IDs
//10. Handle null/empty input safely


data class Employe(val id:Int,val name:String,val department:String,val sallary:Double)

fun Employe.displayInfo(): String{
   return "name:$name \n Id:$id \n Department:$department \n sallary:$sallary "
}
sealed class ResultOfEmployee {

    data class Success(val message: String) : ResultOfEmployee()

    data class Failure(val message: String) : ResultOfEmployee()
}

fun displayResult(result: ResultOfEmployee) {

    when (result) {

        is ResultOfEmployee.Success -> {
            println("SUCCESS: ${result.message}")
        }

        is ResultOfEmployee.Failure -> {
            println("FAILURE: ${result.message}")
        }
    }
}

class EmployeeManager{
    private val employees =mutableListOf<Employe>()

    fun addEmployee(employee:Employe): ResultOfEmployee {
        if(employees.any{it.id ==employee.id})
        {
            return ResultOfEmployee.Failure(
                "Employee with ID ${employee.id} already exists"
            )
        }
        if(employee.name.isBlank())
        {
            return ResultOfEmployee.Failure(
                "Employee with empty name can't exists"
            )

        }
        if(employee.department.isBlank())
        {
            return ResultOfEmployee.Failure(
                "Employee with empty dept can't exists"
            )

        }
        if(employee.sallary<0)
        {

                return ResultOfEmployee.Failure(
                    "Employee with negative sallary can't exists"
                )


        }

            employees.add(employee)
            return ResultOfEmployee.Success("Employee successfully added")




    }

    fun removeEmloyee(employee:Employe): ResultOfEmployee
    {
        if(employees.contains(employee))
        {
            employees.remove(employee)
           return ResultOfEmployee.Success("Successfully deleted")
        }
        else
        {

            return ResultOfEmployee.Failure("this employee not exist")
        }

    }

    fun displayAllEmployee()
    {
        if(employees.isEmpty())
        {
            println("No employee found")
        }
        else
        {
            employees.forEach {
                println(it.displayInfo())
            }
        }
    }

    fun highestPaidEmployee() :String{

        if(employees.isEmpty())
        {
            println("No employee found")
            return "";
        }
        else
        {
            var ind:Int=0;
            var currents=0.0;
            for(i in 0..employees.size-1)
            {
                if(employees[i].sallary>currents)
                {
                    currents=employees[i].sallary
                    ind=i;
                }

            }
           return  employees[ind].name

        }


    }

    fun averageSallary(): Double
    {
        if(employees.isEmpty())
        {
            return 0.0
        }
        else
        {
          val sum=employees.map{it.sallary}.reduce{a,b->a+b}
            return (sum*1.0)/employees.size

        }
    }


    fun filterByDepartment(dept:String):List<String>
    {
        val names= employees.filter{it.department==dept}.map{
             it.name
         }
        return names

    }

    fun sortBySalary(): List<Employe>
    {
        return employees.sortedBy{
            it.sallary
        }
    }


}
fun main()
{
    val e1=Employe(1,"Vansh","CSE",20000.0)
    val e2=Employe(2,"Aditya","ECE",22000.0)
    val e3=Employe(3,"Ansh","CSE",31000.0)
    val e4=Employe(4,"Anand","ENG",29000.0)
    val e5=Employe(5,"Heera","CSE",90000.0)


    val manager= EmployeeManager()
    displayResult(manager.addEmployee(e1))
    displayResult(manager.addEmployee(e2))
    displayResult(manager.addEmployee(e3))
    displayResult(manager.addEmployee(e4))
    displayResult (manager.addEmployee(e5))


    (manager.displayAllEmployee())


    println("sallary wise")
    val sortedsallary= manager.sortBySalary()
    for(it in sortedsallary)
    {
        println(it.displayInfo())
    }

    val samedept=manager.filterByDepartment("CSE")
    for(it in samedept)
    {
        println(it)
    }

    println("highest paid")
    println(manager.highestPaidEmployee())

    println(manager.averageSallary())

    println("After removing one employees")
    manager.removeEmloyee(e5)
    (manager.displayAllEmployee())
}

