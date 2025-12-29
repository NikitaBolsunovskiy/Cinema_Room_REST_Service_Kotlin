package cinema.entities

import cinema.exceptions.SeatNotFoundException
import java.util.UUID
import kotlin.jvm.Throws

data class Seat(
    var row: Int,
    var column: Int,
    var isBooked: Boolean,
    var price: Int,
    var bookingToken: UUID? = null
) {

    init {
        seats.add(this)
    }

    fun toDto() = SeatDto(row + 1, column + 1, price)

    fun book() {
        isBooked = true
        bookingToken = UUID.randomUUID()
    }

    fun unbook() {
        isBooked = false
        bookingToken = null
    }

    companion object {

        val seats = mutableListOf<Seat>()

        @Throws(SeatNotFoundException::class)
        fun fromDto(seatDto: SeatDto): Seat {
            seats.find { it.row == seatDto.row - 1 && it.column == seatDto.column - 1 }?.let { return it }
            throw SeatNotFoundException("The number of a row or a column is out of bounds!")
        }
    }
}