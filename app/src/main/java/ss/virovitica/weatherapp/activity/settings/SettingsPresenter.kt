package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.DelegatesExt
import javax.inject.Inject

class SettingsPresenter @Inject constructor(private val view: ISettingsView): ISettingsPresenter {
    companion object {
        val ZIP_CODE = "zipCode"
        val DEFAULT_ZIP = 94043L
    }
    override var zipCode: Long by DelegatesExt.longPreference(view.ctx, ZIP_CODE, DEFAULT_ZIP)
}