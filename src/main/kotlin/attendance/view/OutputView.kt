package attendance.view

import attendance.model.AttendanceRecord
import java.time.format.DateTimeFormatter

class OutputView {
    fun printThisMonth(nickname: String, attendances: List<AttendanceRecord>) {
        println("\n이번 달 ${nickname}의 출석 기록입니다.")
        println()
        printRecords(attendances)
    }

    fun printRecords(attendances: List<AttendanceRecord>) {
        attendances.forEach { (name, date, dayOfWeek, time, attendanceType) ->
            val dateAndDayOfWeek = DateTimeFormatter.ofPattern("yyyy년 M월 d일 EEEE").format(date)
            val timeString = time ?: "--:--"
            println("$dateAndDayOfWeek $timeString (${attendanceType?.label})")
        }
    }

    fun printFinalResult(nickname: String, lateCount: Int, absenceCount: Int, state: String) {
        println("\n$nickname 님은 지각 ${lateCount}회, 결석 ${absenceCount}회로 ${state}입니다.")
    }
}
