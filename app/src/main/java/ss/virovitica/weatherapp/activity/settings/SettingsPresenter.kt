package ss.virovitica.weatherapp.activity.settings

import ss.virovitica.weatherapp.utility.DelegatesExt
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class SettingsPresenter @Inject constructor(private val view: ISettingsView): ISettingsPresenter, Listener<Long> {
    companion object {
        val ZIP_CODE = "zipCode"
        val DEFAULT_ZIP = 94043L
    }
    override var zipCode: Long by DelegatesExt.longPreference(view.ctx, ZIP_CODE, DEFAULT_ZIP)

    override fun onSuccess(item: Long) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun onError() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}