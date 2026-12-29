package org.avrp.foundation

import zio.test.*

object RuntimeSmokeSpec extends ZIOSpecDefault:
  def spec =
    suite("Scala/ZIO foundation")(
      test("ZIO test runtime evaluates an effect") {
        ZIO.succeed(2 + 2).map(result => assertTrue(result == 4))
      }
    )
