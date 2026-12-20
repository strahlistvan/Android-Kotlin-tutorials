data class Cookie(
    val name: String,
    val softBaked: Boolean,
    val hasFilling: Boolean,
    val price: Double
)

val cookies = listOf(
    Cookie(
        name = "Chocolate Chip",
        softBaked = false,
        hasFilling = false,
        price = 1.69
    ),
    Cookie(
        name = "Banana Walnut", 
        softBaked = true, 
        hasFilling = false, 
        price = 1.49
    ),
    Cookie(
        name = "Vanilla Creme",
        softBaked = false,
        hasFilling = true,
        price = 1.59
    ),
    Cookie(
        name = "Chocolate Peanut Butter",
        softBaked = false,
        hasFilling = true,
        price = 1.49
    ),
    Cookie(
        name = "Snickerdoodle",
        softBaked = true,
        hasFilling = false,
        price = 1.39
    ),
    Cookie(
        name = "Blueberry Tart",
        softBaked = true,
        hasFilling = true,
        price = 1.79
    ),
    Cookie(
        name = "Sugar and Sprinkles",
        softBaked = false,
        hasFilling = false,
        price = 1.39
    )
)

fun main() {
 //   for (cookie in cookies) {
 //       println(cookie)
 //   }
    
    val fullMenu = cookies.map({
        "${it.name} price: ${it.price}"
    })
 
    println("========= FULL MENU ================")
    fullMenu.forEach({ println("${it}") })
    
    val softBakedMenu2 = cookies.filter({ 
        it.softBaked 
    }).map({
      "${it.name} price: ${it.price}"
    })
    
    println("========= SOFT BAKED MENU ===========")
    softBakedMenu2.forEach({ println("${it}") })

    val groupedMenu = cookies.groupBy({
        it.softBaked
    })

    println(groupedMenu)

    val softBakedMenu: List<Cookie> = groupedMenu[true] ?: listOf()
	val crunchyMenu:   List<Cookie> = groupedMenu[false] ?: listOf()

    println("========= SOFT BAKED MENU ===========")
    softBakedMenu.forEach({ println("${it.name}") })
    println("========= CRUNCHY MENU ==============")
    crunchyMenu.forEach({ println("${it.name}") })

    val totalPrice = cookies.fold(0.0, { 
        total, cookie -> total + cookie.price 
    })

    println("All cookies price: ${totalPrice}")
    
    val totalPrice2 = cookies.sumOf({ it -> it.price })
    
    println("All cookies price again: ${totalPrice2}")

    val alphabeticalMenu = cookies.sortedBy({ cookie -> cookie.name })
    println("========= ALPHABETICAL MENU ==============")
    alphabeticalMenu.forEach({ 
        alfakuki -> println("${alfakuki.name}") 
    })
    
}
