package ss.virovitica.weatherapp.activity.main

import ss.virovitica.weatherapp.domain.model.ForecastList

interface IMainView {
    fun getWeather()
    fun setWeather(weekForecast: ForecastList)
}