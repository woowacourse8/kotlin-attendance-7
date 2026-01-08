package attendance.repository

import attendance.Util
import attendance.model.AttendanceRecord
import attendance.model.StudentRecord
import java.time.LocalDate
import java.time.LocalTime

class AttendancesRepository {
    private val attendances = loadAttendances()

    fun findAll() = attendances

    private fun loadAttendances(): List<StudentRecord> {
        val lines = Util.loadResourceFile("attendances.csv")
        return lines.map { line ->
            val data = line.split(",")
            val name = data[0].trim()
            val dateTime = data[1].split(" ")
            val date = LocalDate.parse(dateTime[0])
            val time = LocalTime.parse(dateTime[1])
            StudentRecord(name, AttendanceRecord(date, null, time, null))
        }
    }
}
