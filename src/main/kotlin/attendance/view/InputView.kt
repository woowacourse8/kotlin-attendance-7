package attendance.view

import attendance.model.AttendanceRecord
import camp.nextstep.edu.missionutils.Console

class InputView {
    fun readNickname(): String {
        println("닉네임을 입력해 주세요.")
        return getInput().trim()
    }

    fun readDateAndTime(): String {
        println("\n수정할 날짜와 시간을 입력해 주세요. (종료를 원하시면 q를 입력해 주세요.)")
        return getInput().trim()
    }

    private fun getInput() = Console.readLine() ?: throw IllegalArgumentException("[ERROR] 입력값이 없습니다.")
}
