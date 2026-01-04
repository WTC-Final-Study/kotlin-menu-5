package menu.service

import camp.nextstep.edu.missionutils.Randoms
import menu.constant.Category

object MenuService {
    val menus = mutableMapOf<Category, List<String>>()

    fun initMenus() {
        val japanMenus = "규동, 우동, 미소시루, 스시, 가츠동, 오니기리, 하이라이스, 라멘, 오코노미야끼"
        val koreaMenus = "김밥, 김치찌개, 쌈밥, 된장찌개, 비빔밥, 칼국수, 불고기, 떡볶이, 제육볶음"
        val chinaMenus = "깐풍기, 볶음면, 동파육, 짜장면, 짬뽕, 마파두부, 탕수육, 토마토 달걀볶음, 고추잡채"
        val asiaMenus = "팟타이, 카오 팟, 나시고렝, 파인애플 볶음밥, 쌀국수, 똠얌꿍, 반미, 월남쌈, 분짜"
        val italyMenus = "라자냐, 그라탱, 뇨끼, 끼슈, 프렌치 토스트, 바게트, 스파게티, 피자, 파니니"
        menus[Category.JAPAN] = japanMenus.split(",").map { it.trim() }
        menus[Category.KOREA] = koreaMenus.split(",").map { it.trim() }
        menus[Category.CHINA] = chinaMenus.split(",").map { it.trim() }
        menus[Category.ASIA] = asiaMenus.split(",").map { it.trim() }
        menus[Category.ITALIA] = italyMenus.split(",").map { it.trim() }
    }

    fun getAllMenus(): List<String> {
        val allMenus = mutableListOf<String>()
        menus.forEach { menu ->
            allMenus.addAll(menu.value)
        }
        return allMenus
    }

    fun setMenusByWeek(categories: List<Category>): List<String> {
        val result = mutableListOf<String>()
        categories.forEach { category ->
            result.add(pickRandomMenu(result, menus[category]!!))
        }
        return result
    }

    private fun pickRandomMenu(result: List<String>, menus: List<String>): String {
        while(true) {
            val list = Randoms.shuffle(menus)
            val pickedMenu = list.first()
            if(!result.contains(pickedMenu)) return pickedMenu
        }
    }
}