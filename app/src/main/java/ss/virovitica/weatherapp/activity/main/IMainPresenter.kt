package ss.virovitica.weatherapp.activity.main

import ss.virovitica.weatherapp.domain.model.ForecastList

interface IMainPresenter {
    var zipCode: Long
    fun getWeather()
    fun setWeather(forecastList: ForecastList)
    fun closeDatabase()
    fun openDatabase()
}