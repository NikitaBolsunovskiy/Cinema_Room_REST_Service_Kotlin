package cinema.controllers

import cinema.entities.HallDto
import cinema.entities.ReturnedTicketDto
import cinema.entities.SeatDto
import cinema.entities.StatsDto
import cinema.entities.TicketDto
import cinema.entities.TokenDto
import cinema.services.HallService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class HallController(
    val hallService: HallService
) {
    @GetMapping("/seats")
    fun getHall(): HallDto {
        return hallService.getHallState().toDto()
    }

    @PostMapping("/purchase")
    fun purchaseTicket(@RequestBody seatDto: SeatDto): TicketDto {
        return hallService.bookSeat(seatDto)
    }

    @PostMapping("/return")
    fun returnTicket(@RequestBody tokenDto: TokenDto): ReturnedTicketDto {
        return hallService.unbookSeat(tokenDto)
    }

    @GetMapping("/stats")
    fun getStats(@RequestParam password: String?): StatsDto {
        return hallService.getStats(password ?: "")
    }
}