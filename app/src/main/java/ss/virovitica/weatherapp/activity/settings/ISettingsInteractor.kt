package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.Listener

interface ISettingsInteractor {
    fun reverseGeocode(latitude: Float, longitude: Float, listener: Listener<Long>)
}