package ss.virovitica.weatherapp.ui.activity.main

import ss.virovitica.weatherapp.domain.model.ForecastList

interface IMainPresenter {
    fun getWeather()
    fun setWeather(forecastList: ForecastList)
}