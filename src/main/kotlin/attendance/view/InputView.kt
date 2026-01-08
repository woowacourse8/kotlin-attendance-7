package attendance.view

import attendance.model.AttendanceRecord
import camp.nextstep.edu.missionutils.Console

class InputView {
    fun readNickname(): String {
        println("닉네임을 입력해 주세요.")
        return getInput().trim()
    }

    private fun getInput() = Console.readLine() ?: throw IllegalArgumentException("[ERROR] 입력값이 없습니다.")
}
