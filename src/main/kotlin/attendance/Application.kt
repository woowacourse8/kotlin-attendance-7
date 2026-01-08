package attendance

import attendance.controller.Controller
import attendance.repository.AttendancesRepository
import attendance.service.AttendanceService
import attendance.view.InputView
import attendance.view.OutputView

fun main() {
    val repo = AttendancesRepository()
    val service = AttendanceService()
    val inputView = InputView()
    val outputView = OutputView()
    val controller = Controller(repo, service, inputView, outputView)

    controller.run()
}
