package cinema.entities

import com.fasterxml.jackson.annotation.JsonProperty

data class HallDto(
    @field:JsonProperty("total_rows")
    var totalRows: Int,
    @field:JsonProperty("total_columns")
    var totalColumns: Int,
    @field:JsonProperty("available_seats")
    var availableSeats: List<SeatDto>,
)