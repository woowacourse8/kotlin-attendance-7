package attendance

import attendance.controller.Controller
import attendance.repository.AttendancesRepository
import attendance.service.AttendanceService
import attendance.view.InputView

fun main() {
    val repo = AttendancesRepository()
    val service = AttendanceService()
    val inputView = InputView()
    val controller = Controller(repo, service, inputView)

    controller.run()
}
