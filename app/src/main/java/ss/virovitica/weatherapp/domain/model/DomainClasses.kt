package ss.virovitica.weatherapp.domain.model

import ss.virovitica.weatherapp.data.City

data class ForecastList(val city: City, val country: String, val dailyForecast:List<Forecast>){
    val size: Int
        get() = dailyForecast.size
    operator fun get(position: Int): Forecast = dailyForecast[position]
}
data class Forecast(val date: String, val description: String, val high: Int, val low: Int, val iconUrl: String)