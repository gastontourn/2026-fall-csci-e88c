package org.cscie88c.core.week7

import scala.io.Source
import scala.util.{Try, Success, Failure}

final case class CustomerTransaction(
  customerId: String,
  transactionDate: String,
  transactionAmount: Double
)

object CustomerTransaction {

  /** Parses a CSV line into a CustomerTransaction.
   *
   * @param csvString a line in the form "customerId,transactionDate,transactionAmount"
   * @return Some with the parsed transaction, or None if the line doesn't have
   *         exactly three fields or the amount isn't a valid number
   */
  def apply(csvString: String): Option[CustomerTransaction] = Try {
    // Throws a MatchError (caught by Try) if there aren't exactly three fields
    val Array(customerId, transactionDate, transactionAmount) = csvString.split(",")

    // toDouble throws a NumberFormatException (caught by Try) if the amount isn't numeric
    CustomerTransaction(customerId.trim, transactionDate.trim, transactionAmount.trim.toDouble)
  }.toOption // Success becomes Some, Failure becomes None

  /** Reads a CSV file from the resources folder and returns its valid transactions.
   *
   * Lines that can't be parsed into a CustomerTransaction (dirty rows and the
   * header) are skipped.
   *
   * @param fileName path to the file, relative to the resources folder
   * @return the valid transactions, or an empty list if the file does not
   *         exist or cannot be read
   */
  def readFromCSVFile(fileName: String): List[CustomerTransaction] = Try {
    val source = Source.fromResource(fileName)

    // Parse each line with apply, keeping only Some results
    try source.getLines().flatMap(line => CustomerTransaction(line)).toList
    finally source.close() // Always close the file, even if reading fails
  }.getOrElse(List.empty) // A missing or unreadable file gives an empty list

}