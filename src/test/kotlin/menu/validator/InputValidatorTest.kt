package menu.validator

import menu.service.MenuService
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `코치가 2명 미만으로 입력하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "테스트"
            InputValidator.validateCoach(input)
        }
    }

    @Test
    fun `코치가 5명 초과로 입려되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "테스트,가가,나나,다다,라라,마마,바바"
            InputValidator.validateCoach(input)
        }
    }

    @Test
    fun `코치 닉네임이 2~4글자 범위를 벗어나면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가,나나,다다,라라,마마"
            InputValidator.validateCoach(input)
        }
    }

    @Test
    fun `코치 닉네임이 중복으로 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "나나,나나,다다,라라,마마"
            InputValidator.validateCoach(input)
        }
    }

    @Test
    fun `못 먹는 메뉴가 입력되지 않으면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = ""
            InputValidator.validateNoMenu(input, MenuService.getAllMenus())
        }
    }

    @Test
    fun `못 먹는 메뉴가 3개 이상이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "쌈밥,김치찌,미소시루"
            InputValidator.validateNoMenu(input, MenuService.getAllMenus())
        }
    }

    @Test
    fun `존재하지 않는 메뉴가 못 먹는 메뉴로 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "오리고기"
            InputValidator.validateNoMenu(input, MenuService.getAllMenus())
        }
    }

    @Test
    fun `못 먹는 메뉴를 빈 값으로 입력해도 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            InputValidator.validateNoMenu("", MenuService.getAllMenus())
        }
    }

    @Test
    fun `존재하는 메뉴를 못 먹는 메뉴로 등록하면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            InputValidator.validateNoMenu("김치찌개", MenuService.getAllMenus())
        }
    }
}