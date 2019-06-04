package ss.virovitica.weatherapp.activity.detail

import ss.virovitica.weatherapp.domain.command.RequestDayForecastCommand
import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.RealmHelper
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class DetailInteractor @Inject constructor(private val database: RealmHelper): IDetailInteractor {
    override fun getForecastById(id: String, listener: Listener<Forecast>) {
        var result: Forecast? = RequestDayForecastCommand(id, database).execute()
        if(result == null) {
            result = Forecast()
        }
        listener.onSuccess(result)
    }
}