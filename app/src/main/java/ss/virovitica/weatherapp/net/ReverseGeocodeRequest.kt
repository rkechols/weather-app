package ss.virovitica.weatherapp.net

import android.util.Log
import com.google.gson.Gson
import java.net.URL

class ReverseGeocodeRequest(private val latitude: Double, private val longitude: Double) {
    fun run(): Long?{
        val urlString = "https://reverse.geocoder.api.here.com/6.2/reversegeocode.json?prox=${latitude}%2C${longitude}%2C250&mode=retrieveAddresses&maxresults=1&gen=9&app_id=devportal-demo-20180625&app_code=9v2BkviRwi9Ot26kp2IysQ"
        val forecastJson = URL(urlString).readText()
        Log.d(javaClass.simpleName, forecastJson)
        val myResult: ReverseGeocodeResponse = Gson().fromJson(forecastJson, ReverseGeocodeResponse::class.java)
        return myResult.Response.View[0].Result[0].Location.Address.PostalCode.toLong()
    }
}