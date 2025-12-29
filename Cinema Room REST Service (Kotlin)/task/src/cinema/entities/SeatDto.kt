package cinema.entities

import com.fasterxml.jackson.annotation.JsonProperty

data class SeatDto(
    @field:JsonProperty("row")
    var row: Int,
    @field:JsonProperty("column")
    var column: Int,
    @field:JsonProperty("price")
    var price: Int,
)