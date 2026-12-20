import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class RangeRegulator(initialValue: Int, val minValue: Int, val maxValue: Int) : ReadWriteProperty<Any?, Int> {

    var fieldData = initialValue
    
    override fun getValue(thisRef: Any?, property: KProperty<*>): Int {
    	return fieldData
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int) {
        if (value in minValue..maxValue) {
            fieldData = value
        }
    }
}


open class SmartDevice(var name: String, var category: String)  {
    
    open val deviceType = "unknown"
    
    protected var deviceStatus = "online"
    	get() = field
        set(value) {
           field = value
       }
    
     constructor(name: String, category: String, statusCode: Int) : this(name, category) {
        deviceStatus = when (statusCode) {
            0 -> "offline"
            1 -> "online"
            else -> "unknown"
        }
    }
    
    open fun turnOn() {
        deviceStatus = "online"
    }

    open fun turnOff() {
        deviceStatus = "offline"
    }
}

class SmartTvDevice(deviceName: String, deviceCategory: String) : SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "TV"
    
    var speakerVolume by RangeRegulator(initialValue=50, minValue=1, maxValue=100)
    
    var channelNumber by RangeRegulator(initialValue=1, minValue=1, maxValue=100)
    
    fun increaseSpeakerVolume() {
        speakerVolume++
        println("speaker volume increased to $speakerVolume")
    }

    fun nextChannel() {
        channelNumber++
        println("switch to channel $channelNumber")
    }

    fun prevChannel() {
        channelNumber--
        println("switch to channel $channelNumber")
    }
    
    override fun turnOn() {
        super.turnOn()
        println("$name named Smart TV is turned on. Channel: $channelNumber Volume: $speakerVolume")
    }

    override fun turnOff() {
        super.turnOff()
        println("$name named Smart TV is turned off.")
    }
}

class SmartLightDevice(deviceName: String, deviceCategory: String) : SmartDevice(deviceName, deviceCategory) {
    var brightness by RangeRegulator(initialValue=9, minValue=1, maxValue=10)
    
    fun increaseBrightness() {
        brightness++
        println("Brightness increased to $brightness")
    }
 
     fun decreaseBrightness() {
        brightness--
        println("Brightness decreased to $brightness")
    }
    
    override fun turnOn() {
        super.turnOn()
        println("$name named Smart Light is turned on. Brightness is $brightness")
    }

    override fun turnOff() {
        super.turnOff()
        println("$name named Smart Light is turned off.")
    }
}

class SmartHome(val smartTvDevice: SmartTvDevice, val smartLightDevice: SmartLightDevice) {

    fun turnOnTv() {
        smartTvDevice.turnOn()
    }
    
    fun turnOffTv() {
        smartTvDevice.turnOff()
    }
 
     fun turnOnLight() {
        smartLightDevice.turnOn()
    }
    
    fun turnOffLight() {
        smartLightDevice.turnOff()
    }
 
    fun turnOffAll() {
        smartTvDevice.turnOff()
        smartLightDevice.turnOff()
    }
}


fun main() {
    val droidTV = SmartTvDevice("Android Tv", "Entertainmanetnet")
    println("Device name is ${droidTV.name}")
    droidTV.turnOn()
    droidTV.increaseSpeakerVolume()
    droidTV.increaseSpeakerVolume()
    droidTV.increaseSpeakerVolume()
//    println(droidTV.deviceStatus)
    droidTV.prevChannel()
    droidTV.prevChannel()
    
    val smartLight = SmartLightDevice("Smart Light", "Decoration")
	smartLight.increaseBrightness()
    smartLight.increaseBrightness()
    smartLight.increaseBrightness()
  
    val myHome = SmartHome(droidTV, smartLight)
    myHome.turnOnTv()
    myHome.turnOnLight()
//  	println(myHome.smartTvDevice.deviceStatus)
    myHome.turnOffAll()
//  	println(myHome.smartTvDevice.deviceStatus)

    
}