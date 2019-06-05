package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.IView

interface ISettingsView: IView {
    fun setZipText(zipCode: String)
}