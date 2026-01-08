package attendance.controller

import attendance.repository.AttendancesRepository
import attendance.service.AttendanceService

class Controller(
    private val repo: AttendancesRepository,
    private val service: AttendanceService
) {

    fun run() {
        val attendanceRecords = repo.findAll()
        val rollBook = service.loadRollBook(attendanceRecords)
        println(rollBook)
    }
}
