package org.cscie88c.core.week6

final case class Employee(name: String, age: Int, salary: Int)

object Employee {

  implicit val employeeOrdering: Ordering[Employee] = Ordering.by[Employee, String](_.name)

  def defaultSortEmployees(employees: List[Employee]): List[Employee] = employees.sorted

  def sortEmployeesBySalary(employees: List[Employee]): List[Employee] = {
    val bySalaryDescending: Ordering[Employee] = Ordering.by[Employee, Int](_.salary).reverse
    employees.sorted(bySalaryDescending)
  }

  implicit val employeeAddableTypeclass: AddableTypeclass[Employee] = new AddableTypeclass[Employee] {
    def addTwoValues(a: Employee, b: Employee): Employee = {
      val name =
        if (a.name.isEmpty) b.name
        else if (b.name.isEmpty) a.name
        else s"${a.name},${b.name}"
      Employee(name, a.age + b.age, a.salary + b.salary)
    }
    def getZeroValue(): Employee = Employee("", 0, 0)
  }
  
}
