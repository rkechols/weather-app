package ss.virovitica.weatherapp.activity.main

import ss.virovitica.weatherapp.domain.model.ForecastList
import ss.virovitica.weatherapp.domain.model.RealmHelper
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class MainPresenter @Inject constructor(private val view: IMainView, private val interactor: IMainInteractor, private val database: RealmHelper): IMainPresenter,
    Listener {
    private val zipCode = "45140"

    override fun getWeather(){
        interactor.getWeather(zipCode, this)
    }

    override fun setWeather(forecastList: ForecastList) {
        view.setWeather(forecastList)
    }

    override fun onSuccess(forecastList: ForecastList) {
        database.use{
            deleteAll()
            //copyToRealm(forecastList) //TODO: save things into Realm
        }
        setWeather(forecastList)
    }

    override fun onError() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}