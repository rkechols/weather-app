package ss.virovitica.weatherapp.activity.detail

import org.jetbrains.anko.doAsync
import org.jetbrains.anko.uiThread
import ss.virovitica.weatherapp.domain.command.RequestDayForecastCommand
import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class DetailInteractor @Inject constructor(): IDetailInteractor {
    override fun getForecastById(id: String, listener: Listener<Forecast>) {
        doAsync {
            var result: Forecast? = RequestDayForecastCommand(id).execute()
            if(result == null) {
                result = Forecast()
            }
            uiThread {
                listener.onSuccess(result)
            }
        }
    }
}