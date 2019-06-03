package ss.virovitica.weatherapp.ui.activity.main

import org.jetbrains.anko.doAsync
import org.jetbrains.anko.uiThread
import ss.virovitica.weatherapp.domain.command.RequestForecastCommand
import ss.virovitica.weatherapp.general.Listener
import javax.inject.Inject

class MainInteractor @Inject constructor(): IMainInteractor {
    override fun getWeather(zipCode: String, listener: Listener) {
        doAsync{
            val result = RequestForecastCommand(zipCode).execute()
            uiThread{
                listener.onSuccess(result)
            }
        }
    }
}