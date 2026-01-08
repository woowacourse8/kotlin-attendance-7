package attendance.view

import camp.nextstep.edu.missionutils.Console

class InputView {
    private fun getInput() = Console.readLine() ?: throw IllegalArgumentException("[ERROR] 입력값이 없습니다.")
}
