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
    override fun getWeather(zipCode: String, listener: Listener<ForecastList>) { //TODO: have this get called when the go button is pressed
        doAsync {
            val result = RequestForecastCommand(zipCode).execute()
            uiThread {
                if(result.size > 0) listener.onSuccess(result)
                else listener.onError()
            }
            forecastList = result
            database.use {
                deleteAll()
                copyToRealm(result)
            }
        }
    }

    override fun getForecast(id: String): Forecast? {
        return database.requestForecast(id)
    }

    override fun closeDatabase() {
        database.close()
    }

    override fun openDatabase() {
        database.open()
    }
}