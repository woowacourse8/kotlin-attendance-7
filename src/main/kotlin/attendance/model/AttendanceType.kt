package attendance.model

import java.time.DayOfWeek
import java.time.LocalTime

enum class AttendanceType(val label: String) {
    ATTENDANCE("출석"),
    LATENESS("지각"),
    ABSENCE("결석");

    companion object {
        fun of(dayOfWeek: DayOfWeek, time: LocalTime?): AttendanceType {
            if (time == null) return ABSENCE

            if (dayOfWeek.value == 1) {
                return when {
                    time <= timeOf(MONDAY_LATE) -> ATTENDANCE
                    time <= timeOf(MONDAY_ABSENCE) -> LATENESS
                    else -> ABSENCE
                }
            }

            return when {
                time <= timeOf(EDUCATION_LATE) -> ATTENDANCE
                time <= timeOf(EDUCATION_ABSENCE) -> LATENESS
                else -> ABSENCE
            }
        }

        private fun timeOf(time: String) = LocalTime.parse(time)

        const val EDUCATION_LATE = "10:05"
        const val EDUCATION_ABSENCE = "10:30"
        const val MONDAY_START = "13:00"
        const val MONDAY_LATE = "13:05"
        const val MONDAY_ABSENCE = "13:30"
    }
}
