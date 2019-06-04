package ss.virovitica.weatherapp.domain.command

import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.RealmHelper
import javax.inject.Inject

class RequestDayForecastCommand @Inject constructor(private val id: String): Command<Forecast> {
    companion object{
        val database: RealmHelper by lazy { RealmHelper.instance }
    }
    override fun execute(): Forecast? = database.requestForecast(id)
}