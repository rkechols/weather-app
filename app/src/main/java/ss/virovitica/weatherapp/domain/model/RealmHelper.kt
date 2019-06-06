package ss.virovitica.weatherapp.domain.model

import io.realm.Realm

fun requestForecast(id: String): Forecast? {
    val realm = Realm.getDefaultInstance()
    //val answer: Forecast? = realm.where(Forecast::class.java).equalTo("id", id).findFirst()
    val query = realm.where(Forecast::class.java).equalTo("id", id)
    val answer = query.findFirst()
    val toReturn = if (answer != null) realm.copyFromRealm(answer) else null
    realm.close()
    return toReturn
}

fun setForecast(forecast: ForecastList){
    val realm = Realm.getDefaultInstance()
    realm.beginTransaction()
    realm.deleteAll()
    realm.copyToRealm(forecast)
    realm.commitTransaction()
    realm.close()
}