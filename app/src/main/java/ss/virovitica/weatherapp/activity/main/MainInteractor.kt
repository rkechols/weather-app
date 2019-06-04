package ss.virovitica.weatherapp.activity.main

import org.jetbrains.anko.doAsync
import org.jetbrains.anko.uiThread
import ss.virovitica.weatherapp.domain.command.RequestForecastCommand
import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.ForecastList
import ss.virovitica.weatherapp.domain.model.RealmHelper
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class MainInteractor @Inject constructor(private val database: RealmHelper): IMainInteractor {
    var forecastList: ForecastList? = null
    override fun getWeather(zipCode: String, listener: Listener) {
        doAsync {
            val result = RequestForecastCommand(zipCode).execute()
            uiThread {
                listener.onSuccess(result)
            }
            forecastList = result
            database.use {
                deleteAll()
                copyToRealm(result)
            }
        }
    }

    override fun getForecast(index: Int): Forecast? { //TODO: use this function when they click on one of the ViewHolders
        if(forecastList == null) return null
        return forecastList!![index] //why the heck do I still need the !! operator?
    }
}