package ss.virovitica.weatherapp.di

import dagger.Module
import dagger.Provides
import ss.virovitica.weatherapp.ui.WeatherApp
import javax.inject.Singleton

@Module
class AppModule(private val app: WeatherApp) {
    @Provides @Singleton
    fun provideWeatherApp() = app
    @Provides @Singleton
    fun provideMainModule() = MainModule()
}