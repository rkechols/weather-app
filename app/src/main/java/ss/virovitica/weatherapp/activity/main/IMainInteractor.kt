package ss.virovitica.weatherapp.activity.main

import ss.virovitica.weatherapp.utility.Listener

interface IMainInteractor{
    fun getWeather(zipCode: String, listener: Listener)
}