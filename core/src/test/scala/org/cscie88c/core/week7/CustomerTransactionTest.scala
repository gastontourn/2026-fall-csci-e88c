package org.cscie88c.core.week7

import org.cscie88c.core.testutils.{ StandardTest }
import scala.util.{Try, Success, Failure}

class CustomerTransactionTest extends StandardTest {
  "CustomerTransaction" should {
    "load and clean raw CSV data file" in {
      // Load the file as a lazy stream of lines
      val lines = OptionUtils.lineStreamFromFile("data/dirty-retail-data-sample.csv")
      lines shouldBe defined

      // Parse each line, keeping only valid transactions;
      // the header and malformed rows become None and are dropped
      val transactions = lines.get.flatMap(CustomerTransaction(_)).toList

      transactions shouldBe List(
        CustomerTransaction("CS5295", "11-Feb-13", 35.0),
        CustomerTransaction("CS4768", "15-Mar-15", 39.0),
        CustomerTransaction("CS1217", "16-Nov-11", 99.0),
        CustomerTransaction("CS1850", "20-Nov-13", 78.0),
        CustomerTransaction("CS2724", "06-Feb-12", 93.0)
      )
    }

    "read the 5 valid customer records from the dirty CSV file with readFromCSVFile" in {
      CustomerTransaction.readFromCSVFile("data/dirty-retail-data-sample.csv") should have size 5
    }
  }
}
