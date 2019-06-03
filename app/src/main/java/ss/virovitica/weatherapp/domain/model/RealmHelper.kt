package ss.virovitica.weatherapp.domain.model

import io.realm.Realm

class RealmHelper {
    companion object {
        val instance by lazy { RealmHelper() }
    }

    fun <T> use(f: Realm.() -> T): T {
        val realm = Realm.getDefaultInstance()
        realm.use {
            it.beginTransaction()
            val answer = it.f()
            it.commitTransaction()
            return answer
        }
    }
}