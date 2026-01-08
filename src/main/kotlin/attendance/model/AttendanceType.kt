package attendance.model

import java.time.LocalTime

enum class AttendanceType(val label: String) {
    ATTENDANCE("출석"),
    LATENESS("지각"),
    ABSENCE("결석");

    companion object {
        fun of(time: LocalTime) {

        }
    }
}
