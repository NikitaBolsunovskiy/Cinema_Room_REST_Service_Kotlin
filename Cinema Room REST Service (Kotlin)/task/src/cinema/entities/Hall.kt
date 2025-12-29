package cinema.entities

data class Hall(
    var totalRows: Int,
    var totalColumns: Int,
    var seats: MutableList<MutableList<Seat>>,
) {
    constructor(rowsCount: Int, columnsCount: Int) : this(rowsCount, columnsCount, mutableListOf()) {
        seats = MutableList(rowsCount) { rowIndex ->
            MutableList(columnsCount) { columnIndex ->
                Seat(rowIndex, columnIndex, false, if (rowIndex <= 3) 10 else 8 )
            }
        }
    }

    fun toDto() = HallDto(
        this.totalRows,
        this.totalColumns,
        this.seats.flatten().filter { !it.isBooked }.map { seat ->
            SeatDto(seat.row + 1, seat.column + 1, seat.price)
        }
    )
}