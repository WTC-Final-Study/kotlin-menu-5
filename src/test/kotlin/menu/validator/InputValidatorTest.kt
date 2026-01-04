package menu.validator

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `입력된 코치가 2명 미만이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가가"
            InputValidator.validateCoaches(input)
        }
    }

    @Test
    fun `입력된 코치가 5명 초과하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가가,나나,다다,라라,마마,바바"
            InputValidator.validateCoaches(input)
        }
    }

    @Test
    fun `코치의 이름이 2~4글자를 벗어나면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가나다라마바사,가가,나나,다다"
            InputValidator.validateCoaches(input)
        }
    }
}