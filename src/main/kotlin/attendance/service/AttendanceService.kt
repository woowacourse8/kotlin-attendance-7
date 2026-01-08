package attendance.service

import attendance.model.AttendanceRecord
import attendance.model.AttendanceType
import java.time.LocalDate

class AttendanceService {
    fun loadRollBook(attendanceRecords: List<AttendanceRecord>): Map<String, List<AttendanceRecord>> {
        return checkRollBook(attendanceRecords.groupBy { it.name })
    }

    fun getFinalCount(attendanceRecords: List<AttendanceRecord>): Pair<Int, Int> {
        var latenessCount = attendanceRecords.count {
            it.attendanceType == AttendanceType.LATENESS
        }
        var absenceCount = attendanceRecords.count {
            it.attendanceType == AttendanceType.ABSENCE
        }
        absenceCount += latenessCount / 3
        latenessCount %= 3
        return Pair(latenessCount, absenceCount)
    }

    fun getFinalState(absenceCount: Int): String {
        return when {
            absenceCount < 1 -> "정상 수료"
            absenceCount < 5 -> "경고 대상자"
            absenceCount < 8 -> "면담 대상자"
            else -> "제적 대상자"
        }
    }

    private fun checkRollBook(rollBook: Map<String, List<AttendanceRecord>>): Map<String, List<AttendanceRecord>> {
        return rollBook.toList().associate { (string, records) ->
            string to checkNullDate(string, records)
        }
    }

    private fun checkNullDate(name: String, attendanceRecords: List<AttendanceRecord>): List<AttendanceRecord> {
        val startDate = LocalDate.of(2024, 12, 1)
        val endDateExclusive = LocalDate.of(2025, 1, 1)
        val dateList = attendanceRecords.map { it.date }
        val newRecords = attendanceRecords.toMutableList()

        startDate.datesUntil(endDateExclusive).forEach { date ->
            if (date.dayOfWeek.value in 6..7) return@forEach
            if (date == LocalDate.of(2024, 12, 25)) return@forEach
            if (!dateList.contains(date)) newRecords.add(AttendanceRecord(name, date, null, null, null))
        }

        return newRecords.sortedBy { it.date }
    }
}
