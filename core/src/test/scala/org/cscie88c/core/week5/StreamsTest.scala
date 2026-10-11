package org.cscie88c.core.week5

import org.cscie88c.core.testutils.{ StandardTest }
import Streams.Dog

class StreamsTest extends StandardTest {

  // Bonus problem unit tests
  "calling healthyDogs" should {
    "return only the healthy dogs from a sample of 5" in {
      val sample = Streams.dogs.take(5).toList
      val result = Streams.healthyDogs(LazyList.from(sample)).toList

      result.forall(_.hasCurrentShots) shouldBe true
      result shouldBe sample.filter(_.hasCurrentShots)
    }

    "return 5 healthy dogs when taking 5 from the infinite stream" in {
      val result = Streams.healthyDogs(Streams.dogs).take(5).toList

      result should have size 5
      result.forall(_.hasCurrentShots) shouldBe true
    }
  }

  "calling averageHealthyAge" should {
    "return the average age of the healthy dogs in a sample of 5" in {
      val sample = Streams.dogs.take(5).toList
      val healthyAges = sample.filter(_.hasCurrentShots).map(_.age)
      val expected =
        if (healthyAges.isEmpty) 0.0
        else healthyAges.sum.toDouble / healthyAges.size

      Streams.averageHealthyAge(LazyList.from(sample), 5) shouldBe (expected +- 0.001)
    }

    "return an average between 0 and 15" in {
      val result = Streams.averageHealthyAge(Streams.dogs, 5)

      result should be >= 0.0
      result should be <= 15.0
    }

    "return the correct average for a known set of dogs" in {
      val knownDogs = LazyList(
        Dog("dog-a", 4, hasCurrentShots = true),
        Dog("dog-b", 10, hasCurrentShots = false),
        Dog("dog-c", 8, hasCurrentShots = true),
        Dog("dog-d", 2, hasCurrentShots = false),
        Dog("dog-e", 6, hasCurrentShots = true)
      )

      Streams.averageHealthyAge(knownDogs, 5) shouldBe 6.0
    }
  }
}
