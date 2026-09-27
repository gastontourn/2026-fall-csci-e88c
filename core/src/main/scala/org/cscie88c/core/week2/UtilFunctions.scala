package org.cscie88c.core.week2

object UtilFunctions {

  /** Tests whether a word reads the same forwards and backwards.
    *
    * The comparison is exact: case and any non-letter characters (spaces,
    * punctuation) are significant, so "Racecar" and "ten.et" are both false.
    *
    * @param word
    *   the string to test; the empty string counts as a palindrome
    * @return
    *   true if the word equals its reverse
    */
  def isPalindrome(word: String): Boolean = word == word.reverse

  /** Calculates the median of an unsorted list of values.
    *
    * For an odd number of values, this is the middle value of the sorted list.
    * For an even number, it's the mean of the two middle values.
    *
    * @param dataset
    *   the values to find the median of; must not be empty
    * @return
    *   the median value
    * @throws IllegalArgumentException
    *   if the dataset is empty
    */
  def median(dataset: List[Double]): Double = {
    val sorted = dataset.sorted
    val n = sorted.length

    if (n == 0)
      // An empty dataset has no middle value, so there's nothing sensible to return.
      throw new IllegalArgumentException("median of empty list")
    else if (n % 2 == 1)
      // Odd length: integer division lands exactly on the middle index.
      // e.g. n = 7 -> index 3, with three values either side.
      sorted(n / 2)
    else
      // Even length: no single middle, so average the two straddling the centre.
      // e.g. n = 6 -> indices 2 and 3.
      (sorted(n / 2 - 1) + sorted(n / 2)) / 2
  }

}
