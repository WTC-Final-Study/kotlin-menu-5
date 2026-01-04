package menu.service

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MenuServiceTest {

    @Test
    fun `5개의 중복되지 않는 랜덤 메뉴를 생성한다`() {
        CategoryGenerator.initCategory()
        MenuService.initMenus()
        assertTrue(
            MenuService.setMenusByWeek(CategoryGenerator.categories).size == 5
        )
    }
}