package ss.virovitica.weatherapp.ui.activity.main

import ss.virovitica.weatherapp.general.Listener

interface IMainInteractor{
    fun getWeather(zipCode: String, listener: Listener)
}