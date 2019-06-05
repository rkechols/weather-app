package ss.virovitica.weatherapp.activity.settings

interface ISettingsPresenter {
    var zipCode: Long
    fun reverseGeocode(latitude: Double, longitude: Double)
    fun unsubscribe()
}