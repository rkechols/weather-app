package ss.virovitica.weatherapp.di

import dagger.Module
import dagger.Provides
import ss.virovitica.weatherapp.activity.detail.*
import ss.virovitica.weatherapp.domain.command.RequestDayForecastCommand
import ss.virovitica.weatherapp.domain.model.RealmHelper

@Module
class DetailModule {
    @Provides @PerActivity
    fun provideDetailView(activity: DetailActivity): IDetailView = activity
    @Provides @PerActivity
    fun provideDetailPresenter(presenter: DetailPresenter): IDetailPresenter = presenter
    @Provides @PerActivity
    fun provideDetailInteractor(interactor: DetailInteractor): IDetailInteractor = interactor
    @Provides
    fun provideDayForecastCommand(activity: DetailActivity, realm: RealmHelper): RequestDayForecastCommand {
        return RequestDayForecastCommand(activity.getForecastId(), realm)
    }
}