package menu.service

import menu.model.Category
import menu.model.MenuList

object MenuService {

    private lateinit var menus: Map<Category, List<String>>

    init {
        initMenus()
    }

    fun initMenus() {
        val japan = MenuList.JAPAN.toString().split(",").map { it.trim() }
        val korea = MenuList.KOREA.toString().split(",").map { it.trim() }
        val china = MenuList.CHINA.toString().split(",").map { it.trim() }
        val asian = MenuList.ASIAN.toString().split(",").map { it.trim() }
        val italy = MenuList.ITALY.toString().split(",").map { it.trim() }
        menus = mapOf(
            Category.JAPAN to japan,
            Category.KOREA to korea,
            Category.CHINA to china,
            Category.ASIAN to asian,
            Category.ITALIA to italy
        )
    }

    fun getAllMenus(): List<String> {
        return menus.values.flatten()
    }
}