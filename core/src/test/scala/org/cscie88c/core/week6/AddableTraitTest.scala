package org.cscie88c.core.week6

import org.cscie88c.core.testutils.{ StandardTest }

class AddableTraitTest extends StandardTest {

  "plus" should {

    "add two MyInt values correctly" in {
      MyInt(5).plus(MyInt(3)) shouldBe MyInt(8)
      MyInt(20).plus(MyInt(40)) shouldBe MyInt(60)
      MyInt(0).plus(MyInt(7)) shouldBe MyInt(7)
      MyInt(-4).plus(MyInt(-6)) shouldBe MyInt(-10)
    }

    "add two MyBool values correctly" in {
      MyBool(true).plus(MyBool(false)) shouldBe MyBool(true)
      MyBool(false).plus(MyBool(true)) shouldBe MyBool(true)
      MyBool(true).plus(MyBool(true)) shouldBe MyBool(true)
      MyBool(false).plus(MyBool(false)) shouldBe MyBool(false)
    }

  }

}
