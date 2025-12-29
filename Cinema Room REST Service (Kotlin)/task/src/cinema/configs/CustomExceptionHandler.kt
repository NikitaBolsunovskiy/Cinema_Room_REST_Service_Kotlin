package cinema.configs

import cinema.exceptions.CustomExceptionMessage
import cinema.exceptions.SeatAlreadyBookedException
import cinema.exceptions.SeatNotFoundException
import cinema.exceptions.WrongPasswordException
import cinema.exceptions.WrongTokenException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class CustomExceptionHandler {

    @ExceptionHandler(SeatNotFoundException::class)
    fun handleSeatNotFoundException(e: SeatNotFoundException): ResponseEntity<CustomExceptionMessage> {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(CustomExceptionMessage(e.message))
    }
    @ExceptionHandler(SeatAlreadyBookedException::class)
    fun handleSeatAlreadyBookedException(e: SeatAlreadyBookedException): ResponseEntity<CustomExceptionMessage> {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(CustomExceptionMessage(e.message))
    }

    @ExceptionHandler(WrongTokenException::class)
    fun handleWrongTokenException(e: WrongTokenException): ResponseEntity<CustomExceptionMessage> {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(CustomExceptionMessage(e.message))
    }

    @ExceptionHandler(WrongPasswordException::class)
    fun handleWrongPasswordException(e: WrongPasswordException): ResponseEntity<CustomExceptionMessage> {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(CustomExceptionMessage(e.message))
    }

}