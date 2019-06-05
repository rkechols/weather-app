package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.Listener

interface ISettingsInteractor {
    fun reverseGeocode(latitude: Double, longitude: Double, listener: Listener<Long>)
    fun unsubscribe()
}