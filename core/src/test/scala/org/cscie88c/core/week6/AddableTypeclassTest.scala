package org.cscie88c.core.week6

import org.cscie88c.core.testutils.{ StandardTest }

class AddableTypeclassTest extends StandardTest {
  
  "AddableAggregator" should {

    "sum a list of integers" in {
      AddableAggregator.sumWithAddable(List(1, 2, 3, 4)) shouldBe 10
      AddableAggregator.sumWithAddable(List(5, -8, 3)) shouldBe 0
      AddableAggregator.sumWithAddable(List(42)) shouldBe 42
      AddableAggregator.sumWithAddable(List.empty[Int]) shouldBe 0
    }

    "sum a list of booleans" in {
      AddableAggregator.sumWithAddable(List(false, true, false)) shouldBe true
      AddableAggregator.sumWithAddable(List(true, true)) shouldBe true
      AddableAggregator.sumWithAddable(List(false, false, false)) shouldBe false
      AddableAggregator.sumWithAddable(List.empty[Boolean]) shouldBe false
    }

    "sum a list of employees" in {
      AddableAggregator.sumWithAddable(List(Employee("ken", 25, 80000), Employee("burns", 35, 90000))) shouldBe
        Employee("ken,burns", 60, 170000)
    }

  }

}
