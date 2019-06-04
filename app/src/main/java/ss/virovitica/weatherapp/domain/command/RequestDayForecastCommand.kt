package ss.virovitica.weatherapp.domain.command

import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.RealmHelper
import javax.inject.Inject

class RequestDayForecastCommand(private val id: String): Command<Forecast> {
    @Inject lateinit var database: RealmHelper
    override fun execute(): Forecast? = database.requestForecast(id)
}