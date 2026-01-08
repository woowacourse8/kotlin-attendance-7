package attendance.controller

import attendance.Util
import attendance.model.AttendanceRecord
import attendance.repository.AttendancesRepository
import attendance.service.AttendanceService
import attendance.view.InputView

class Controller(
    private val repo: AttendancesRepository,
    private val service: AttendanceService,
    private val inputView: InputView,

    ) {
    fun run() {
        val attendanceRecords = repo.findAll()
        val rollBook = service.loadRollBook(attendanceRecords)
        val nickname = getValidNickname(rollBook)

    }

    private fun getValidNickname(rollBook: Map<String, List<AttendanceRecord>>): String {
        return Util.retryUntilValid {
            val input = inputView.readNickname()
            if (!rollBook.containsKey(input)) throw IllegalArgumentException("[ERROR] 존재하지 않는 닉네임입니다.")
            input
        }
    }
}
