package ss.virovitica.weatherapp.net

import io.realm.RealmObject

data class ForecastResult(val city: City, val list: List<Forecast>)
data class City(val id: Long = -1, val name: String = "UNINITIALIZED", val coord: Coordinates = Coordinates(),
                val country: String = "UNINITIALIZED", val population: Int = -1)//: RealmObject() //TODO: make this work in Realm
data class Coordinates(val lon: Float = 0F, val lat: Float = 0F)//: RealmObject() //TODO: make this work in Realm
data class Forecast(val dt: Long, val temp: Temperature, val pressure: Float, val humidity: Int, val weather: List<Weather>,
                    val speed: Float, val deg: Int, val clouds: Int, val rain: Float)
data class Temperature(val day: Float, val min: Float, val max: Float, val night: Float, val eve: Float, val morn: Float)
data class Weather(val id: Long, val main: String, val description: String, val icon: String)