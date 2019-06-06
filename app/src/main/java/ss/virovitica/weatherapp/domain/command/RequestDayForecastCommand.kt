package ss.virovitica.weatherapp.domain.command

import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.requestForecast

class RequestDayForecastCommand(private val id: String) : Command<Forecast> {

    override fun execute(): Forecast? = requestForecast(id)
}