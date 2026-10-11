package org.cscie88c.core.week5

import scala.math

object FunctionUtils {

  case class CustomerTransaction(customerId: String, transactionDate: String, transactionAmount: Double)

  // Problem 1
  def colorToCode(color: String): (Int, Int, Int) = color.toLowerCase match {
    case "black" => (0, 0, 0)
    case "red" => (255, 0, 0)
    case "lime" => (0, 255, 0)
    case "blue" => (0, 0, 255)
    case "yellow" => (255, 255, 0)
    case _ => (255, 255, 255) // covers "white" and any other colour
  }

  // Returns "Fizz", "Buzz", "FizzBuzz" or the number itself as a string.
  def fizzBuzzString(n: Int): String = n match {
    case x if x % 3 == 0 && x % 5 == 0 => "FizzBuzz"
    case x if x % 3 == 0 => "Fizz"
    case x if x % 5 == 0 => "Buzz"
    case _ => n.toString
  }

  // Returns the FizzBuzz strings for every integer from 1 to n.
  def fizzBuzz(n: Int): List[String] = (1 to n).map(fizzBuzzString).toList

  // Problem 2
  // Returns the tangent of an angle in degrees.
  // Not defined at -90 and 90, where tan has no value.
  def tanDegrees: PartialFunction[Double, Double] = {
    case degrees if degrees != -90.0 && degrees != 90.0 =>
      math.tan(math.toRadians(degrees))
  }

  // Returns the sum of all transaction amounts greater than 100.0
  def totalHighValueTransactions(transactionList: List[CustomerTransaction]): Double = {
    transactionList.collect {
      case CustomerTransaction(_, _, amount) if amount > 100.0 => amount
    }.sum
  }

  // Problem 3
  // Returns a new function that calls f with its two arguments in reverse order.
  def flip2[A, B, C](f: (A, B) => C): (B, A) => C = (b, a) => f(a, b)

  // Write a generic function sampleList parameterized by type A, that returns the first 5 elements of a list of type A.
  def sampleList[A](list: List[A]): List[A] = list.take(5)

}
