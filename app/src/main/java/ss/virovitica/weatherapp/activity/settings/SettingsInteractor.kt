package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.Listener

class SettingsInteractor: ISettingsInteractor {
    override fun reverseGeocode(latitude: Float, longitude: Float, listener: Listener<Long>) {
        val zip = 84606L //TODO
        listener.onSuccess(zip)
    }
}