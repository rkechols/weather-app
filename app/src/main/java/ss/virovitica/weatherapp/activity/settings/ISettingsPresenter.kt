package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.Presenter

interface ISettingsPresenter: Presenter {
    var zipCode: Long
    fun reverseGeocode(latitude: Double, longitude: Double)
}