package ss.virovitica.weatherapp.ui

import android.app.Application
import io.realm.Realm

class WeatherApp: Application() {
    companion object{
        lateinit var instance: WeatherApp
            private set
        lateinit var realm: Realm
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        //initialize Realm
        Realm.init(instance)
        realm = Realm.getDefaultInstance() //first open
    }

    override fun onTerminate() {
        realm.close() //last close
        super.onTerminate()
    }
}