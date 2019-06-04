package ss.virovitica.weatherapp.activity.detail

import android.content.Context
import android.os.Bundle
import android.support.v4.content.ContextCompat
import android.support.v7.app.AppCompatActivity
import android.widget.TextView
import com.bumptech.glide.Glide
import dagger.android.AndroidInjection
import kotlinx.android.synthetic.main.activity_detail.*
import org.jetbrains.anko.ctx
import org.jetbrains.anko.doAsync
import org.jetbrains.anko.uiThread
import ss.virovitica.weatherapp.R
import ss.virovitica.weatherapp.domain.command.RequestDayForecastCommand
import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.utility.color
import javax.inject.Inject

class DetailActivity: AppCompatActivity(), IDetailView {
    companion object {
        val ID = "DetailActivity:id"
        val CITY_NAME = "DetailActivity:cityName"
    }
    private lateinit var presenter: IDetailPresenter

    @Inject
    fun inject(presenterIn: IDetailPresenter){
        presenter = presenterIn
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        AndroidInjection.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        title = intent.getStringExtra(CITY_NAME)
        doAsync {
            val result: Forecast? = RequestDayForecastCommand(intent.getLongExtra(ID, -1)).execute()
            if(result != null) {
                uiThread { setForecast(result) }
            }
        }
    }

    override fun setForecast(forecast: Forecast) = with(forecast){
        Glide.with(ctx).load(forecast.iconUrl).into(icon)
        supportActionBar?.subtitle = date
        weatherDescription.text = description

    }

    private fun bindWeather(vararg views: Pair<Int, TextView>) = views.forEach {
        it.second.text = it.first.toString()
        it.second.setTextColor(color(when (it.first) {
            in -50..0 -> android.R.color.holo_red_dark
            in 0..15 -> android.R.color.holo_orange_dark
            else -> android.R.color.holo_green_dark
        }))
    }
}