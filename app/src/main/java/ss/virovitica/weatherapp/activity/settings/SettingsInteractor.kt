package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.domain.command.RequestReverseGeocodeCommand
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class SettingsInteractor @Inject constructor(): ISettingsInteractor {
    override fun reverseGeocode(latitude: Double, longitude: Double, listener: Listener<Long>) {
        val zip = RequestReverseGeocodeCommand(latitude, longitude).execute()
        if(zip == null) listener.onError()
        else listener.onSuccess(zip)
    }
}