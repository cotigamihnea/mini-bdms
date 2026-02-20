case class Database(tables: List[Table]) {
  // TODO 3.0
  override def toString: String = {
    val tablesString = tables.map(_.toString).mkString("\n")
    s"Database:\n$tablesString"
  }

  // TODO 3.1
  def insert(tableName: String): Database = {
    if (tables.contains(tableName)) this
    else Database(tables :+ Table(tableName, List()))
  }

  // TODO 3.2
  def update(tableName: String, newTable: Table): Database = {
    val updatedTables = tables.map { table =>
      if (table.name == tableName) newTable else table
    }
    if (tables.map(_.name).contains(tableName)) Database(updatedTables)
    else Database(tables :+ newTable)
  }

  // TODO 3.3
  def delete(tableName: String): Database = {
    val updatedTables = tables.filterNot(_.name == tableName)
    Database(updatedTables)
  }

  // TODO 3.4
  def selectTables(tableNames: List[String]): Option[Database] = {
    val selectedTables = tables.filter(table => tableNames.contains(table.name))
    if (selectedTables.isEmpty) None
    else Some(Database(selectedTables))
  }

  // TODO 3.5
  // Implement indexing here
  def apply(index: Int): Table = tables(index)

  // function made by me, finds a table by its name
  def getTable(tableName: String): Option[Table] = {
    tables.find(_.name == tableName)
  }
  
}
