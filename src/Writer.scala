package org.nsvformat

class Writer(writer: java.io.Writer) {
  def writeRow(row: Seq[String]): Unit = {
    row.foreach { cell =>
      writer.write(Nsv.escape(cell))
      writer.write('\n')
    }
    writer.write('\n')
  }

  def writeRows(rows: Seq[Seq[String]]): Unit =
    rows.foreach(writeRow)
}
