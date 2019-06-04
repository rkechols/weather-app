package ss.virovitica.weatherapp.activity.main

import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.utility.Listener

interface IMainInteractor{
    fun getWeather(zipCode: String, listener: Listener)
    fun getForecast(index: Int): Forecast?
}