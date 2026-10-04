package org.cscie88c.core.week4

object ListUtils {
  // complete the function below
  def initDoubleList(initValue: Double)(size: Int): List[Double] = List.fill(size)(initValue)

  // complete the functions below using currying
  def ones: Int => List[Double] = initDoubleList(1.0) _
  def zeros: Int => List[Double] = initDoubleList(0.0) _

  /** Counts how often each character appears in a sentence, ignoring spaces.
   * Counts are case-sensitive, so 'H' and 'h' are counted separately.
   *
   * @param sentence the input text
   * @return a map from each character to the number of times it occurs
   */
  def charCounts(sentence: String): Map[Char, Int] =
    sentence
      .filter(_ != ' ')     // ignore the space character
      .groupBy(identity)    // group identical characters: 'l' -> "lll"
      .view
      .mapValues(_.length)  // replace each group with its size: 'l' -> 3
      .toMap                // convert the view back into a regular Map

  /** Returns the n most frequent characters from a frequency map.
   * Ties are returned in no guaranteed order. The returned map does
   * not preserve ranking order.
   *
   * @param n           the number of characters to return
   * @param frequencies a map from each character to its count
   * @return a map of the n characters with the highest counts
   */
  def topN(n: Int)(frequencies: Map[Char, Int]): Map[Char, Int] =
    frequencies
      .toList                 // convert to a list so it can be sorted
      .sortWith(_._2 > _._2)  // sort by count, highest first
      .take(n)                // keep the top n
      .toMap                  // convert back into a map

}
