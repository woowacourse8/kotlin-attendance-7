package attendance.model

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class AttendanceRecord(
    val name: String,
    val date: LocalDate,
    var dayOfWeek: DayOfWeek?,
    var time: LocalTime?,
    var attendanceType: AttendanceType?
) {
    init {
        dayOfWeek = date.dayOfWeek
        attendanceType = AttendanceType.of(dayOfWeek!!, time)

        require(date != dateOf(CHRISTMAS)) { "[ERROR] ${format().format(date)}은 등교일이 아닙니다." }
        require(date in dateOf(START_PERIOD)..dateOf(END_PERIOD)) { "[ERROR] ${format().format(date)}은 등교일이 아닙니다." }
        require(dayOfWeek?.value in 1..5) { "[ERROR] ${format().format(date)}은 등교일이 아닙니다." }

        if (time != null && dayOfWeek?.value in 2..5)
            require(time!! in timeOf(EDUCATION_START)..timeOf(EDUCATION_END)) { ERROR_IS_NOT_HOURS }

        if (time != null && dayOfWeek?.value == 1)
            require(time!! in timeOf(MONDAY_START)..timeOf(EDUCATION_END)) { ERROR_IS_NOT_HOURS }
    }

    companion object {
        fun dateOf(date: String) = LocalDate.parse(date)
        fun timeOf(time: String) = LocalTime.parse(time)
        fun format() = DateTimeFormatter.ofPattern("yyyy년 M월 d일 EEEE")

        const val ERROR_IS_NOT_HOURS = "[ERROR] 교육 운영 시간이 아닙니다."
        const val CHRISTMAS = "2024-12-25"
        const val START_PERIOD = "2024-12-01"
        const val END_PERIOD = "2024-12-31"
        const val MONDAY_START = "13:00"
        const val EDUCATION_START = "10:00"
        const val EDUCATION_END = "18:00"
    }
}
