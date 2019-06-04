package ss.virovitica.weatherapp.activity.detail

import android.content.Context
import android.content.Intent
import android.os.Bundle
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
        val ID_KEY = "DetailActivity:id"
        val CITY_NAME_KEY = "DetailActivity:cityName"
        fun newIntent(context: Context, id: String): Intent {
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra(ID_KEY, id)
            return intent
        }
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
        title = intent.getStringExtra(CITY_NAME_KEY)
        doAsync {
            val result: Forecast? = RequestDayForecastCommand(intent.getStringExtra(ID_KEY)).execute()
            if(result != null) {
                uiThread {
                    //setForecast(result) //TODO
                }
            }
        }
    }

    override fun setForecast(forecast: Forecast) = with(forecast){
        Glide.with(ctx).load(forecast.iconUrl).into(icon)
        supportActionBar?.subtitle = date
        weatherDescription.text = description
        bindWeather(high to maxTemperature, low to minTemperature)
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