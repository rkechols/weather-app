package ss.virovitica.weatherapp.activity.settings

import org.jetbrains.anko.longToast
import ss.virovitica.weatherapp.R
import ss.virovitica.weatherapp.utility.DelegatesExt
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class SettingsPresenter @Inject constructor(private val view: ISettingsView, private val interactor: ISettingsInteractor): ISettingsPresenter, Listener<Long> {
    companion object {
        val ZIP_CODE = "zipCode"
        val DEFAULT_ZIP = 94043L
    }
    override var zipCode: Long by DelegatesExt.longPreference(view.ctx, ZIP_CODE, DEFAULT_ZIP)

    override fun reverseGeocode(latitude: Double, longitude: Double){
        interactor.reverseGeocode(latitude, longitude, this)
    }

    override fun onSuccess(item: Long) {
        zipCode = item
        view.setZipText(zipCode.toString())
    }

    override fun onError() {
        view.ctx.longToast(R.string.zipCode_not_found)
    }

    override fun unsubscribe() {
        interactor.unsubscribe()
    }
}