package ss.virovitica.weatherapp.ui.activity

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.RecyclerView
import org.jetbrains.anko.*
import ss.virovitica.weatherapp.R
import ss.virovitica.weatherapp.ui.adapter.ForecastListAdapter
import ss.virovitica.weatherapp.domain.command.RequestForecastCommand

class MainActivity : AppCompatActivity() { //TODO: continue reading about Kotlin at section 13.3
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //set up the recycler view
        val forecastList: RecyclerView = find(R.id.forecast_list)
        forecastList.layoutManager = LinearLayoutManager(this)
        doAsync{
            val result = RequestForecastCommand("45140").execute()
            uiThread{
                forecastList.adapter = ForecastListAdapter(result){toast(it.date)}
            }
        }
    }
}
