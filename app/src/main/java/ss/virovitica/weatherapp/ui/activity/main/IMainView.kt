package ss.virovitica.weatherapp.ui.activity.main

import ss.virovitica.weatherapp.domain.model.ForecastList

interface IMainView {
    fun getWeather()
    fun setWeather(weekForecast: ForecastList)
}