package org.cscie88c.core.week7

import scala.concurrent.{Future}
import scala.util.{Try, Success, Failure}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.util.Random
import scala.collection.parallel.CollectionConverters._

object FutureUtils {
  
  val rnd = new Random()

  /** Simulates an asynchronous call to a credit score service.
   *
   * @param applicantId the applicant to look up
   * @return a Future that completes with a score from 300 to 800, or fails
   *         with a RuntimeException (simulated timeout) 1 out of 5 times
   */
  def creditScoreAPI(applicantId: Int): Future[Int] = Future {
    // nextInt(5) returns 0 to 4, so this fails 1 out of 5 times on average
    if (rnd.nextInt(5) < 1)
      throw new RuntimeException(s"Timeout retrieving credit score for applicant $applicantId")

    // Random score from 300 to 800 inclusive
    rnd.between(300, 801)
  }

  /** Prints the credit score of an applicant once the credit score call completes.
   *
   * Returns immediately; the message is printed later, when the Future finishes.
   *
   * @param applicantId the applicant to look up
   */
  def printCreditScore(applicantId: Int): Unit =
    creditScoreAPI(applicantId).onComplete {
      case Success(score) => println(s"The credit score for $applicantId is: $score")
      case Failure(_)     => println(s"Cannot get credit score for $applicantId at this time")
    }

  /** Checks whether an applicant passes the credit check.
   *
   * @param applicantId the applicant to look up
   * @return a Future with the credit score and true if it is greater than 600,
   *         or false otherwise; fails if the credit score call fails
   */
  def passedCreditCheck(applicantId: Int): Future[(Int, Boolean)] = {
    creditScoreAPI(applicantId).map(score => (score, score > 600))
  }

  /** Asynchronously calculates the factorial of n.
   *
   * @param n a non-negative number
   * @return a Future that completes with n!, or fails with an
   *         IllegalArgumentException if n is negative
   */
  def futureFactorial(n: Int): Future[Int] = Future {
    // Recursive helper: x! = x * (x - 1)!, with 0! and 1! equal to 1
    def factorial(x: Int): Int =
      if (x <= 1) 1
      else x * factorial(x - 1)

    // Throwing inside the Future completes it as failed rather than crashing
    if (n < 0)
      throw new IllegalArgumentException(s"Factorial is not defined for negative numbers: $n")

    factorial(n)
  }

  /** Asynchronously calculates the number of permutations of r items from n,
   * using nPr = n! / (n - r)!.
   *
   * @param n the total number of items (at most 12, since larger factorials overflow an Int)
   * @param r the number of items selected
   * @return a Future with nPr, or a failed Future if r > n
   */
  def futurePermutations(n: Int, r: Int): Future[Int] = {
    val nFactorial = futureFactorial(n)
    val nMinusRFactorial = futureFactorial(n - r)

    for {
      numerator   <- nFactorial
      denominator <- nMinusRFactorial
    } yield numerator / denominator
  }

  /** Asynchronously calculates the average credit score of a list of applicants.
   *
   * Calls that fail (simulated timeouts) are skipped, and the average is taken
   * over the scores that were retrieved.
   *
   * @param idList the applicants to look up
   * @return a Future with the average score, or a failed Future if no
   *         scores could be retrieved
   */
  def asyncAverageCreditScore(idList: List[Int]): Future[Double] = {
    // Start a call for each applicant and gather the results into one Future
    Future.traverse(idList) { id =>
      // A failed call becomes None instead of failing the whole result
      creditScoreAPI(id).map(Option(_)).recoverWith {
        case _: RuntimeException => Future.successful(None)
      }
    }.map { results =>
      // Keep only the scores that were retrieved
      val successful = results.flatten
      // Avoid dividing by zero when there are no scores to average
      if (successful.isEmpty)
        throw new NoSuchElementException("No credit scores could be retrieved")
      // toDouble gives a decimal average rather than rounding down
      successful.sum.toDouble / successful.size
    }
  }

  /** Multiplies two numbers after a deliberate 1-second delay, to simulate
   * a slow computation.
   *
   * @param x the first number
   * @param y the second number
   * @return the product of x and y
   */
  def slowMultiplication(x: Long, y: Long): Long = {
    // Block the current thread for 1 second (1000 milliseconds)
    Thread.sleep(1000)
    x * y
  }

  /** Calculates the factorial of n concurrently, using slowMultiplication
   * for each step and a parallel collection to spread the work across threads.
   *
   * @param n a non-negative number (at most 20, since larger factorials overflow a Long)
   * @return n!, or 1 when n is 0 or 1
   */
  def concurrentFactorial(n: Long): Long = {
    // Base case: 0! and 1! are both 1
    if (n <= 1) 1L
    // Start at 2, since multiplying by 1 changes nothing; toVector splits efficiently,
    // and par processes chunks on several threads. reduce can combine results in any
    // order, which is safe because multiplication is associative
    else (2L to n).toVector.par.reduce(slowMultiplication)
  }

  /** Calculates the factorial of n sequentially, using slowMultiplication
   * for each step.
   *
   * @param n a non-negative number (at most 20, since larger factorials overflow a Long)
   * @return n!, or 1 when n is 0 or 1
   */
  def sequentialFactorial(n: Long): Long = {
    // Base case: 0! and 1! are both 1
    if (n <= 1) 1L
    // Recursive case: n! = n * (n - 1)!, each step waiting 1 second
    else slowMultiplication(n, sequentialFactorial(n - 1))
  }

}
