package org.cscie88c.core.week7

import org.cscie88c.core.testutils.{FuturesTest}
import scala.concurrent.Future
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

class FutureUtilsTest extends FuturesTest {
  
  "Any future function" should {
    "return a future assertion" in {
      def futureAdd2(x: Int) = Future(x + 2)
      futureAdd2(5).map { x =>
        x shouldBe 7
      }
    }
  }

  "FutureFunctions" when {
    "calling creditScoreAPI" should {
      "return a credit score greater than 300" in {
        // Turn each call into a Future[Option[Int]]: Some(score) on success,
        // None on the simulated timeout, so failures don't fail the test
        val results: Seq[Future[Option[Int]]] = (1 to 20).map { id =>
          FutureUtils.creditScoreAPI(id).map(Option(_)).recoverWith {
            case _: RuntimeException => Future.successful(None)
          }
        }

        // Wait for all calls to finish, then check every successful score
        Future.sequence(results).map { scores =>
          scores.flatten.foreach(score => score should (be >= 300 and be <= 800))
          succeed
        }
      }
    }

    "calling futureFactorial" should {
      "return 24 for an input of 4" in {
        FutureUtils.futureFactorial(4).map(result => result shouldBe 24)
      }
    }

    "calling futurePermutations" should {
      "return 20 for n = 5 and r = 2" in {
        FutureUtils.futurePermutations(5, 2).map(result => result shouldBe 20)
      }

      "return n! when r equals n" in {
        FutureUtils.futurePermutations(4, 4).map(result => result shouldBe 24)
      }

      "return 1 when r is 0" in {
        FutureUtils.futurePermutations(4, 0).map(result => result shouldBe 1)
      }
    }

    "calling asyncAverageCreditScore" should {
      "return an average score greater than 300 and less than 800" in {
        FutureUtils.asyncAverageCreditScore((1 to 20).toList).map { average =>
          average should (be > 300.0 and be < 800.0)
        }
      }
    }
  }

}

class ParallelFactorialTest extends AnyWordSpec with Matchers {

  "ParallelFunctions" when {
    "comparing sequentialFactorial and concurrentFactorial" should {
      "show when the concurrent version becomes noticeably faster" in {
        // Runs a block and returns its result with the elapsed time in milliseconds
        def timed[A](block: => A): (A, Long) = {
          val start = System.nanoTime()
          val result = block
          (result, (System.nanoTime() - start) / 1000000)
        }

        println(s"Available cores: ${Runtime.getRuntime.availableProcessors}")

        List(2, 3, 4, 5, 8, 10).foreach { n =>
          val (sequentialResult, sequentialMs) = timed(FutureUtils.sequentialFactorial(n))
          val (concurrentResult, concurrentMs) = timed(FutureUtils.concurrentFactorial(n))

          println(f"n = $n%2d  sequential: $sequentialMs%5d ms  concurrent: $concurrentMs%5d ms")

          // Both versions must give the same answer
          concurrentResult shouldBe sequentialResult
        }
      }
    }
  }
}
