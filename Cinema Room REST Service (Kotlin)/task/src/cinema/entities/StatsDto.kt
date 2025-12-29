package cinema.entities

import com.fasterxml.jackson.annotation.JsonProperty

data class StatsDto(
    @field:JsonProperty("current_income")
    val currentIncome: Int,
    @field:JsonProperty("number_of_available_seats")
    val numberOfAvailableSeats: Int,
    @field:JsonProperty("number_of_purchased_tickets")
    val numberOfPurchasedTickets: Int,
)