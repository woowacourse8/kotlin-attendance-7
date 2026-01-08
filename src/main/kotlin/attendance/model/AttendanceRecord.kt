package attendance.model

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

data class AttendanceRecord(
    val date: LocalDate,
    val dayOfWeek: DayOfWeek?,
    val time: LocalTime?,
    val attendanceType: AttendanceType?
)
