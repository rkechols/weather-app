package ss.virovitica.weatherapp.activity.main

import ss.virovitica.weatherapp.domain.model.ForecastList
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class MainPresenter @Inject constructor(private val view: IMainView, private val interactor: IMainInteractor): IMainPresenter, Listener<ForecastList> {
    private val zipCode = "10117"

    override fun getWeather(){
        interactor.getWeather(zipCode, this as Listener<ForecastList>)
    }

    override fun setWeather(forecastList: ForecastList) {
        view.setWeather(forecastList)
    }

    override fun onSuccess(item: ForecastList) {
        setWeather(item)
    }

    override fun onError() {
        view.toast("Failed to load the forecast")
    }

    override fun closeDatabase() {
        interactor.closeDatabase()
    }
}