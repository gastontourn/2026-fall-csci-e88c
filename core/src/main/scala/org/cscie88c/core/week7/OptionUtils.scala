package org.cscie88c.core.week7

import scala.io.Source
import scala.util.{Try, Success, Failure}

object OptionUtils {

  /** Counts the characters in a file from the resources folder.
   *
   * @param fileName path to the file, relative to src/main/resources
   * @return Success with the character count, or Failure if the
   *         file does not exist or cannot be read
   */
  def fileCharCount(fileName: String): Try[Long] = Try {
    // fromResource doesn't fail on a missing file, so check first
    // and throw inside the Try to turn it into a Failure
    if (getClass.getClassLoader.getResource(fileName) == null)
      throw new NoSuchElementException(s"Resource not found: $fileName")

    val source = Source.fromResource(fileName)
    // Count characters one at a time; a Long avoids overflow on large files
    try source.foldLeft(0L)((count, _) => count + 1)
    finally source.close() // Always close the file, even if reading fails
  }

  /** Returns a description of the character count for a resource file.
   *
   * @param fileName path to the file, relative to src/main/resources
   * @return "number of characters: <count>" if the file was read,
   *         or "error opening file" if it doesn't exist or can't be read
   */
  def charCountAsString(fileName: String): String =
    fileCharCount(fileName)
      // On Success, turn the count into the message; a Failure passes through unchanged
      .map(count => s"number of characters: $count")
      .getOrElse("error opening file")

  /** Creates a lazy stream of the lines in a resource file.
   *
   * @param fileName path to the file, relative to src/main/resources
   * @return Some with the file's lines (read on demand, without line endings),
   *         or None if the file does not exist or cannot be opened
   */
  def lineStreamFromFile(fileName: String): Option[LazyList[String]] = Try {
    if (getClass.getClassLoader.getResource(fileName) == null)
      throw new NoSuchElementException(s"Resource not found: $fileName")

    // Lines are read lazily as the list is used
    Source.fromResource(fileName).getLines().to(LazyList)
  }.toOption  // Success becomes Some, Failure becomes None
}
