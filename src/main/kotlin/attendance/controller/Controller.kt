package attendance.controller

import attendance.Util
import attendance.model.AttendanceRecord
import attendance.repository.AttendancesRepository
import attendance.service.AttendanceService
import attendance.view.InputView
import attendance.view.OutputView
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import kotlin.math.abs

class Controller(
    private val repo: AttendancesRepository,
    private val service: AttendanceService,
    private val inputView: InputView,
    private val outputView: OutputView
    ) {
    fun run() {
        val rawRecords = repo.findAll()
        val rollBook = service.loadRollBook(rawRecords)
        val nickname = getValidNickname(rollBook)

        val attendanceRecords = rollBook.getValue(nickname)
        outputView.printThisMonth(nickname, attendanceRecords)

        val (dateTime, isQuit) = getValidDateAndTime()
        val (late, absence) = service.getFinalCount(attendanceRecords)
        val state = service.getFinalState(absence)

        outputView.printFinalResult(nickname, late, absence, state)
    }

    private fun getValidNickname(rollBook: Map<String, List<AttendanceRecord>>): String {
        return Util.retryUntilValid {
            val input = inputView.readNickname()
            if (!rollBook.containsKey(input)) throw IllegalArgumentException("[ERROR] 등록되지 않은 닉네임입니다.")
            input
        }
    }

    private fun getValidDateAndTime(): Pair<LocalDateTime?, Boolean> {
        return Util.retryUntilValid {
            val input = inputView.readDateAndTime()
            if (input == "q")
                return@retryUntilValid Pair(null, true)

            val data = input.split(" ")
            require(data.size == 2) { "[ERROR] 잘못된 형식을 입력하였습니다." }
            val timeData = data[0].split(".")
            require(timeData.size == 2) {"[ERROR] 잘못된 형식을 입력하였습니다."}
            val month = timeData[0].toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 잘못된 형식을 입력하였습니다.")
            val day = timeData[1].toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 잘못된 형식을 입력하였습니다.")
            val date = LocalDate.of(24, month, day)
            val time = LocalTime.parse(data[1]) ?: throw IllegalArgumentException("[ERROR] 잘못된 형식을 입력하였습니다.")
            Pair(LocalDateTime.of(date, time), false)
        }


    }
}
