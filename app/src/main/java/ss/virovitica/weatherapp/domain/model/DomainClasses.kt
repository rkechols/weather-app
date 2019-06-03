package ss.virovitica.weatherapp.domain.model

import io.realm.RealmList
import io.realm.RealmObject
import ss.virovitica.weatherapp.net.City

data class ForecastList(val city: City = City(), val country: String = "UNINITIALIZED",
                        val dailyForecast: RealmList<Forecast> = RealmList()){//: RealmObject() { //TODO: make this work in Realm
    val size: Int
        get() = dailyForecast.size
    operator fun get(position: Int) = dailyForecast[position]
}

data class Forecast(val date: String = "UNINITIALIZED", val description: String = "UNINITIALIZED",
                    val high: Int = 0, val low: Int = 0, val iconUrl: String = "UNINITIALIZED")//: RealmObject() //TODO: make this work in Realm