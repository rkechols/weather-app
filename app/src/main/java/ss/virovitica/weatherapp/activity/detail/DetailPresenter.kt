package ss.virovitica.weatherapp.activity.detail

import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class DetailPresenter @Inject constructor(private val view: IDetailView, private val interactor: IDetailInteractor): IDetailPresenter, Listener<Forecast> {
    override fun getForecastById(id: String) {
        interactor.getForecastById(id, this)
    }

    override fun onSuccess(item: Forecast) {
        //view.setForecast(item) //TODO
        view.toast("TODO: show a different forecast")
    }

    override fun onError() {
        view.toast("Failed to load the forecast")
    }
}