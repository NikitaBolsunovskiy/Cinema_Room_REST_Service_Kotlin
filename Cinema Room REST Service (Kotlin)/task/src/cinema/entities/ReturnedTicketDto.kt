package cinema.entities

import com.fasterxml.jackson.annotation.JsonProperty

data class ReturnedTicketDto(
    @field:JsonProperty("returned_ticket")
    val returnedTicketDto: SeatDto,
)