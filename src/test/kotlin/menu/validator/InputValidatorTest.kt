package menu.validator

import menu.service.MenuService
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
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

    @Test
    fun `금지 메뉴가 3개 이상 입력되면 예외가 발생한다`() {
        MenuService.initMenus()
        val menus = MenuService.getAllMenus()
        assertThrows<IllegalArgumentException> {
            val input = "규동,우동,미소시루"
            InputValidator.validateBanMenus(input, menus)
        }
    }

    @Test
    fun `존재하지 않는 메뉴가 입력되면 예외가 발생한다`() {
        MenuService.initMenus()
        val menus = MenuService.getAllMenus()
        assertThrows<IllegalArgumentException> {
            val input = "규동,진라면"
            InputValidator.validateBanMenus(input, menus)
        }
    }

    @Test
    fun `빈 값을 입력하면 정상 작동한다`() {
        MenuService.initMenus()
        val menus = MenuService.getAllMenus()
        assertDoesNotThrow {
            val input = ""
            InputValidator.validateBanMenus(input, menus)
        }
    }

    @Test
    fun `2개 이하의 금지 메뉴를 입력하면 정상 작동한다`() {
        MenuService.initMenus()
        val menus = MenuService.getAllMenus()
        assertDoesNotThrow {
            val input = "우동,나시고렝"
            InputValidator.validateBanMenus(input, menus)
        }
    }
}