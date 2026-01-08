package attendance

import attendance.controller.Controller
import attendance.repository.AttendancesRepository
import attendance.service.AttendanceService

fun main() {
    val repo = AttendancesRepository()
    val service = AttendanceService()
    val controller = Controller(repo, service)

    controller.run()
}
