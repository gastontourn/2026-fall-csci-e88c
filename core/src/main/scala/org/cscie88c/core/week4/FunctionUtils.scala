package org.cscie88c.core.week4

object FunctionUtils {

  /** Applies f to x repeatedly, n times: f(f(...f(x)...)).
   *
   * @param n number of times to apply f
   * @param x the starting value
   * @param f the function to apply
   * @return the result after n applications of f
   */
  def applyNtimes(n: Int)(x: Int)(f: Int => Int): Int =
    // Range used only to run the fold n times
    (1 to n)
      // Start from x; at each step, apply f to the current value
      .foldLeft(x)((result, _) => f(result))

  /** Raises x to the power n by multiplying by x, n times, starting from 1.
   *
   * @param x the base
   * @param n the exponent; if n <= 0, returns 1
   * @return x raised to the power n
   */
  def myPositivePower(x: Int, n: Int): Int = applyNtimes(n)(1)(_ * x)

  /** Wraps f in a new function that logs each call before running f.
   *
   * Nothing is printed or computed when deferredExecutor is called; that only
   * happens when the returned function is called with an input.
   *
   * @param name the executor name to include in the log line
   * @param f the function to run
   * @return a function that logs its input, then returns f(input)
   */
  def deferredExecutor(name: String)(f: Int => Int): Int => Int =
    // Anonymous function; captures name and f
    (input: Int) => {
      println(s"running on deferred executor ${name} with value ${input}")
      f(input)
    }
}
