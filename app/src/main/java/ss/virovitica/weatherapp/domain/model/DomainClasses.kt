package ss.virovitica.weatherapp.domain.model

import ss.virovitica.weatherapp.data.City

data class ForecastList(val city: City = City(), val country: String = "UNINITIALIZED", val dailyForecast: List<Forecast> = ArrayList(0)){
    val size: Int
        get() = dailyForecast.size
    operator fun get(position: Int) = dailyForecast[position]
}
data class Forecast(val date: String, val description: String, val high: Int, val low: Int, val iconUrl: String)