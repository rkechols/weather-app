package ss.virovitica.weatherapp.activity.settings

import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableObserver
import io.reactivex.schedulers.Schedulers
import ss.virovitica.weatherapp.net.ApiClient
import ss.virovitica.weatherapp.net.ReverseGeocodeResponse
import ss.virovitica.weatherapp.utility.Listener
import javax.inject.Inject

class SettingsInteractor @Inject constructor(private val apiClient: ApiClient): ISettingsInteractor {
    private var disposable: CompositeDisposable? = null
    override fun reverseGeocode(latitude: Double, longitude: Double, listener: Listener<Long>) {
        disposable = CompositeDisposable()
        disposable?.add(apiClient.reverseGeocode(latitude, longitude)
            .observeOn(AndroidSchedulers.mainThread())
            .subscribeOn(Schedulers.io())
            .subscribeWith(object: DisposableObserver<ReverseGeocodeResponse>(){
                override fun onNext(response: ReverseGeocodeResponse) =
                    listener.onSuccess(response.Response.View[0].Result[0].Location.Address.PostalCode.toLong())
                override fun onError(e: Throwable) = listener.onError()
                override fun onComplete() {}
            })
        )
    }

    override fun unsubscribe() {
        if(disposable?.isDisposed == false) disposable?.dispose()
    }
}