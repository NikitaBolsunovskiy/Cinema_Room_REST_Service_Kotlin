package cinema.services

import cinema.entities.Hall
import cinema.entities.ReturnedTicketDto
import cinema.entities.Seat
import cinema.entities.SeatDto
import cinema.entities.StatsDto
import cinema.entities.TicketDto
import cinema.entities.TokenDto
import cinema.exceptions.SeatAlreadyBookedException
import cinema.exceptions.WrongTokenException
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class HallService {

    val hall = Hall(9, 9)

    fun getHallState() = hall

    @Throws(SeatAlreadyBookedException::class)
    fun bookSeat(seatDto: SeatDto): TicketDto {
        val seat = Seat.fromDto(seatDto)
        if (seat.isBooked) throw SeatAlreadyBookedException("The ticket has been already purchased!")
        seat.book()

        return TicketDto(
            token = seat.bookingToken.toString(),
            ticket = seat.toDto()
        )
    }

    @Throws(WrongTokenException::class)
    fun unbookSeat(tokenDto: TokenDto): ReturnedTicketDto {
        val seat = hall.seats.flatten().find { it.bookingToken.toString() == tokenDto.token } ?: throw WrongTokenException("Wrong token!")
        seat.unbook()
        return ReturnedTicketDto(
            returnedTicketDto = seat.toDto()
        )
    }

    @Throws(WrongTokenException::class)
    fun getStats(password: String): StatsDto {

        if (password != "super_secret") throw WrongTokenException("The password is wrong!")

        return StatsDto(
            currentIncome = hall.seats.flatten().sumOf { if(it.isBooked) it.price else 0 },
            numberOfAvailableSeats = hall.seats.flatten().count { !it.isBooked },
            numberOfPurchasedTickets = hall.seats.flatten().count { it.isBooked }
        )

    }
}