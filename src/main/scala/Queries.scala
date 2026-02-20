object Queries {
  def query_1(db: Database, ageLimit: Int, cities: List[String]): Option[Table] = {
    db.getTable("Customers").map(_.filter(
      And(
        Field("age", _.toInt > ageLimit),
        Any(cities.map(city => Field("city", _ == city)))
      )
    ).sort("id"))
  }

  def query_2(db: Database, date: String, employeeID: Int): Option[Table] = {
    db.getTable("Orders").map(_.filter(
      And(
        Field("date", _ > date),
        Field("employee_id", _ != employeeID.toString)
      )
    ).select(List("order_id", "cost")).sort("cost", ascending = false))
  }

  def query_3(db: Database, minCost: Int): Option[Table] = {
    db.getTable("Orders").map(_.filter(
      Field("cost", _.toInt > minCost)
    ).select(List("order_id", "employee_id", "cost")).sort("employee_id"))
  }

}
