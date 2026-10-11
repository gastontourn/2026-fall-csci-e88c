package org.cscie88c.core.week5

import java.util.UUID
import scala.util.Random

object Streams {
  val rnd = new Random()
  def uuid: String = UUID.randomUUID.toString.replaceAll("-", "")

  case class Dog(name: String, age: Int, hasCurrentShots: Boolean)

  // Every multiple of 5 from 0 to 100, inclusive.
  val mult5: LazyList[Int] = LazyList.range(0, 101, 5)

  // An infinite stream of random integers from 0 to 15, inclusive.
  val randIntStream: LazyList[Int] = LazyList.continually(rnd.nextInt(16))

  // An infinite stream of dogs with random names, ages and vaccination status.
  val dogs: LazyList[Dog] = LazyList.continually(
    Dog(
      name = s"dog-${uuid}",
      age = rnd.nextInt(16),
      hasCurrentShots = rnd.nextBoolean()
    )
  )

  // Returns a stream containing only the dogs with current shots.
  def healthyDogs(dogs: LazyList[Dog]): LazyList[Dog] = dogs.filter(_.hasCurrentShots)

  // Returns the average age of the healthy dogs among the first sampleSize dogs.
  def averageHealthyAge(allDogs: LazyList[Dog], sampleSize: Int): Double = {
    val healthyAges = healthyDogs(allDogs.take(sampleSize)).map(_.age).toList
    if (healthyAges.isEmpty) 0.0
    else healthyAges.sum.toDouble / healthyAges.size
  }

}
