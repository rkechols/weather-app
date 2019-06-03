package ss.virovitica.weatherapp.domain.model

import io.realm.RealmList
import io.realm.RealmObject
import ss.virovitica.weatherapp.net.City

data class ForecastList(val city: City = City(), val country: String = "UNINITIALIZED",
                        val dailyForecast: RealmList<Forecast> = RealmList()): RealmObject() {
    val size: Int
        get() = dailyForecast.size
    operator fun get(position: Int) = dailyForecast[position]
}

data class Forecast(val date: String, val description: String, val high: Int, val low: Int, val iconUrl: String): RealmObject()