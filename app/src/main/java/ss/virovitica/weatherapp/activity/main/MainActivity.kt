package ss.virovitica.weatherapp.activity.main

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import dagger.android.AndroidInjection
import kotlinx.android.synthetic.main.activity_main.*
import org.jetbrains.anko.longToast
import ss.virovitica.weatherapp.R
import ss.virovitica.weatherapp.adapter.ForecastListAdapter
import ss.virovitica.weatherapp.domain.model.ForecastList
import javax.inject.Inject

class MainActivity: AppCompatActivity(), IMainView { //TODO: I tried doing chapter 19 in Realm not SQLite, and got wrecked. but, I read on to chapter 23
    private lateinit var presenter: IMainPresenter
    private lateinit var adapter: ForecastListAdapter

    @Inject
    fun inject(presenterIn: IMainPresenter, adapterIn: ForecastListAdapter){
        presenter = presenterIn
        adapter = adapterIn
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        AndroidInjection.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //set up the recycler view
        forecastList.layoutManager = LinearLayoutManager(this)
        forecastList.adapter = adapter
        //get weather (async)
        getWeather()
    }

    override fun onDestroy() {
        presenter.closeDatabase()
        super.onDestroy()
    }

    override fun getWeather() = presenter.getWeather()

    override fun setWeather(weekForecast: ForecastList){ //callback from getWeather
        adapter.cityName = weekForecast.city?.name
        adapter.weekForecast = weekForecast
        adapter.notifyDataSetChanged()
    }

    override fun toast(message: String) {
        longToast(message)
    }
}
