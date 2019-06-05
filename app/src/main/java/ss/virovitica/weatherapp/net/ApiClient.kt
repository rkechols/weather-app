package ss.virovitica.weatherapp.net

import io.reactivex.Observable
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiClient @Inject constructor(private val retrofit: Retrofit) {
    companion object{
        const val TIMEOUT_SECONDS: Long = 10
        const val BASE_URL = "https://reverse.geocoder.api.here.com/"
        const val PATH = "6.2/reversegeocode.json"

        const val PROX = "prox"
        const val MODE = "mode"
        const val MAX_RESULTS = "maxresults"
        const val GEN = "gen"
        const val APP_ID = "app_id"
        const val APP_CODE = "app_code"

        const val C = "%2C"
        const val TWOFIFTY = "250"
        const val MODE_VAL = "retrieveAddresses"
        const val MAX_RESULTS_VAL = "1"
        const val GEN_VAL = "9"
        const val APP_ID_VAL = "devportal-demo-20180625"
        const val APP_CODE_VAL = "9v2BkviRwi9Ot26kp2IysQ"
    }

    fun reverseGeocode(latitude: Double, longitude: Double): Observable<ReverseGeocodeResponse> {
        val proxVal = latitude.toString() + C + longitude.toString() + C + TWOFIFTY
        return retrofit.create(GeocodeClient::class.java).getZipcode(proxVal, MODE_VAL, MAX_RESULTS_VAL, GEN_VAL, APP_ID_VAL, APP_CODE_VAL)
    }

    private interface GeocodeClient{
        @GET(PATH)
        fun getZipcode(@Query(PROX) prox: String, @Query(MODE) mode: String, @Query(MAX_RESULTS) max: String,
                       @Query(GEN) gen: String, @Query(APP_ID) id: String, @Query(APP_CODE) code: String): Observable<ReverseGeocodeResponse>
    }
}