
type Row = Map[String, String]
type Tabular = List[Row]

case class Table (tableName: String, tableData: Tabular) {
  // TODO 1.0
  def header: List[String] = tableData.head.keys.toList
  def data: Tabular = tableData
  def name: String = tableName


  // TODO 1.1
  override def toString: String = {
    val headerString = header.mkString(",")
    val dataString = data.map(_.values.mkString(",")).mkString("\n")
    s"$headerString\n$dataString"
  }

  // TODO 1.3
  def insert(row: Row): Table = {
    if (tableData.contains(row)) this
    else Table(tableName, tableData :+ row)
  }

  // TODO 1.4
  def delete(row: Row): Table = Table(tableName, tableData.filterNot(_.equals(row)))


  // TODO 1.5
  def sort(column: String, ascending: Boolean = true): Table = {
    val sortedData = tableData.sortBy(row => row.getOrElse(column, ""))
    Table(tableName, if (ascending) sortedData else sortedData.reverse)
  }

  // TODO 1.6
  def select(columns: List[String]): Table = {
    val selectedData = tableData.map { row =>
      columns.map(col => (col, row.getOrElse(col, ""))).toMap
    }
    Table(tableName, selectedData)
  }

  // TODO 1.7
  // Construiti headerele noi concatenand numele tabelei la headere
  def cartesianProduct(otherTable: Table): Table = {
    def prefixRow(row: Row, tableName: String): Row =
     row.map { case (key, value) => (s"$tableName.$key", value) }
    val newData = this.tableData.flatMap { row1 =>
      otherTable.tableData.map {
        row2 => prefixRow(row1, this.tableName) ++ prefixRow(row2, otherTable.tableName)
      }
    }
    Table(s"${this.tableName}_x_${otherTable.tableName}", newData)
  }

  // TODO 1.8
  def join(other: Table)(col1: String, col2: String): Table = ???

  // TODO 2.3
  def filter(f: FilterCond): Table = {
    val filteredData = tableData.filter(row => f.eval(row).getOrElse(false))
    Table(tableName, filteredData)
  }
  
  // TODO 2.4
  def update(f: FilterCond, updates: Map[String, String]): Table = {
    val updatedData = tableData.map{ row =>
      if (f.eval(row).getOrElse(false)) {
        updates.foldLeft(row) { 
          case (acc, (key, value)) => acc + ((key, value)) 
        }
      } else {
        row
      }
    }
    Table(tableName, updatedData)
  }

  // TODO 3.5
  // Implement indexing
  def apply(index: Int): Row = tableData(index)
}

object Table {
  // TODO 1.2
  def fromCSV(csv: String): Table = {
    val lines = csv.split("\n").toList
    val header = lines.head.split(",").toList
    val data = lines.tail.map { line =>
      val values = line.split(",")
      header.zip(values).toMap
    }
    Table(header.mkString(","), data)
  }

  // TODO 1.9
  def apply(name: String, s: String): Table = {
    val lines = s.split("\n").toList
    val header = lines.head.split(",").toList
    val data = lines.tail.map { line =>
      val values = line.split(",")
      header.zip(values).toMap
    }
    Table(name, data)
  }

}