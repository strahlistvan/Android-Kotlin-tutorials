enum class Daypart {
    MORNING
   ,MIDDAY
   ,AFTERNOON
   ,EVENING
   ,OVERNIGHT
}

data class Event(
  val title:             String
 ,val description: 	     String? = null
 ,val daypart:	   	     Daypart
 ,val durationInMinutes: Int
)

fun main() {

   val event = Event( title = "Study Kotlin"
                     ,description = "Commit to studying Kotlin at least 15 minutes per day"
                     ,daypart = Daypart.EVENING
                     ,durationInMinutes = 15 )
   println(event)

    
   val event1 = Event(title = "Wake up", description = "Time to get up", daypart = Daypart.MORNING, durationInMinutes = 0)
   val event2 = Event(title = "Eat breakfast", daypart = Daypart.MORNING, durationInMinutes = 15)
   val event3 = Event(title = "Learn about Kotlin", daypart = Daypart.AFTERNOON, durationInMinutes = 30)
   val event4 = Event(title = "Practice Compose", daypart = Daypart.AFTERNOON, durationInMinutes = 60)
   val event5 = Event(title = "Watch latest DevBytes video", daypart = Daypart.AFTERNOON, durationInMinutes = 10)
   val event6 = Event(title = "Check out latest Android Jetpack library", daypart = Daypart.EVENING, durationInMinutes = 45)
   
   val eventList: List<Event> = mutableListOf(event1, event2, event3, event4, event5, event6)
   
   println("=== FULL EVENT LIST ===")
   eventList.forEach({ evt -> println("${evt.title}") })
   
   val shortEventList : List<Event> = eventList.filter({
       it -> it.durationInMinutes < 60
   })
   
    println("=== SHORT EVENT LIST ===")
    shortEventList.forEach({ evt -> println("${evt.title}") })

    println("=== GROUPED EVENT COUNT BY DAYPART ===")
    var groupedEventList = eventList.groupBy({ it.daypart })
    groupedEventList.forEach({ it -> println("${it.key}: ${it.value.size} events") })
    
    println("=== GROUPED EVENT COUNT BY DAYPART ===")
    groupedEventList.forEach({ (daypart, eventList) -> println("${daypart}: ${eventList.size} events") })

    println("Last event of the day: ${eventList[eventList.size - 1].title}")
    println("Last event of the day: ${eventList.last().title}")

    val durationOfEvent = if (eventList[0].durationInMinutes < 60) {
        "short"
    } else {
        "long"
    }
	println("Duration of first event of the day: $durationOfEvent")

    val durationOfEvent2 = if (eventList[0] in shortEventList) {
        "short"
    } else {
        "long"
    }
	println("Duration of first event of the day: $durationOfEvent")

}