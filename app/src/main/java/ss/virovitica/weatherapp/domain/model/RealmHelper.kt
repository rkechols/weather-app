package ss.virovitica.weatherapp.domain.model

import io.realm.Realm
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RealmHelper @Inject constructor() {

    var realm: Realm = Realm.getDefaultInstance()

    fun <T> use(f: Realm.() -> T): T {
        val realm = Realm.getDefaultInstance()
        val answer: T
        realm.beginTransaction()
        answer = realm.f()
        realm.commitTransaction()
        realm.close()
        return answer
    }

    fun requestForecast(id: String): Forecast? {
        var answer: Forecast? = null
        use {
            answer = where(Forecast::class.java).equalTo("id", id).findFirst()
        }
        return answer
    }

    fun close(){
        realm.close()
    }

    fun open() {
        realm = Realm.getDefaultInstance()
    }
}