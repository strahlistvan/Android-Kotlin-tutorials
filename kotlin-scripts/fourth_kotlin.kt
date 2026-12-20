
fun main() {
  val rockPlanets = arrayOf<String>("Mercury", "Venus", "Earth", "Mars")
  val gasPlanets  = arrayOf<String>("Jupiter", "Saturn", "Uranus", "Neptune")
  val solarSystemArray = rockPlanets + gasPlanets  
  println(solarSystemArray[0])
  solarSystemArray[2] = "Little Earth"
  println(solarSystemArray[2])

    val newSolarSystem = arrayOf("Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
  println(newSolarSystem.size)
  
  val solarSystemList = mutableListOf<String>("Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune")
  println(solarSystemList.size)

  println(solarSystemList.indexOf("Mercury"))
  solarSystemList.add("Earth 2")
  
  solarSystemList.add(3, "Theia")
  solarSystemList[3] = "Future Moon"
 
  for (planet in solarSystemList) {
      println(planet)
  }
  
  solarSystemList.remove("Future Moon")
  if ("Future Moon" in solarSystemList) {
      println("Megvan")
  }
  else {
      println("Nincs meg")
  }

  println("Kotlin".hashCode())
  
  val solarSystemSet = mutableSetOf("Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune")
  println(solarSystemSet.size)
  solarSystemSet.add("Pluto")
  println(solarSystemSet.size)
  println(solarSystemSet.contains("Pluto"))

  val solarSystemMoonMap = mutableMapOf(
    "Mercury" to 0,
    "Venus" to 0,
    "Earth" to 1,
    "Mars" to 2,
    "Jupiter" to 79,
    "Saturn" to 82,
    "Uranus" to 27,
    "Neptune" to 14
  )

  solarSystemMoonMap["Pluto"] = 5
  println(solarSystemMoonMap.size)
  println("Moons of Jupiter: ${solarSystemMoonMap.get("Jupiter")}")
  println("Moons of Theia: ${solarSystemMoonMap.get("Theia")}")
  
  
}