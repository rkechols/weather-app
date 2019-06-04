package ss.virovitica.weatherapp.domain.command

import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.RealmHelper

class RequestDayForecastCommand(private val id: String, private val database: RealmHelper) : Command<Forecast> {
    override fun execute(): Forecast? = database.requestForecast(id)
}