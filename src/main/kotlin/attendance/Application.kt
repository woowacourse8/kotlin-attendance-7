package attendance

import attendance.repository.AttendancesRepository

fun main() {
    println(AttendancesRepository().findAll())
}
