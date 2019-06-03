package ss.virovitica.weatherapp.di

import dagger.Module
import dagger.android.ContributesAndroidInjector
import ss.virovitica.weatherapp.activity.main.MainActivity

@Module
abstract class ActivityModule {
    @PerActivity
    @ContributesAndroidInjector(modules = [MainModule::class])
    abstract fun contributeMainActivity(): MainActivity
}