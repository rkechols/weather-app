package ss.virovitica.weatherapp.utility

import ss.virovitica.weatherapp.domain.model.ForecastList

interface Listener {
    fun onSuccess(forecastList: ForecastList)
    fun onError()
}