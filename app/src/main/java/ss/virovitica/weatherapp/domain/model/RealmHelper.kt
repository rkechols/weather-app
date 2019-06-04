package ss.virovitica.weatherapp.domain.model

import io.realm.Realm

class RealmHelper {
    companion object {
        val instance by lazy { RealmHelper() }
    }

    val realm: Realm = Realm.getDefaultInstance()

    fun <T> use(f: Realm.() -> T): T {
        val realm = Realm.getDefaultInstance()
        realm.use {
            it.beginTransaction()
            val answer = it.f()
            it.commitTransaction()
            return answer
        }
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
}