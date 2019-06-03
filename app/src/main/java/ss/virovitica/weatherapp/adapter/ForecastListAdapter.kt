package ss.virovitica.weatherapp.adapter

import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.item_forecast.view.*
import ss.virovitica.weatherapp.R
import ss.virovitica.weatherapp.domain.model.Forecast
import ss.virovitica.weatherapp.domain.model.ForecastList
import ss.virovitica.weatherapp.utility.ctx

class ForecastListAdapter(private val itemClick: (Forecast) -> Unit): RecyclerView.Adapter<ForecastListAdapter.ViewHolder>(){
    var weekForecast: ForecastList = ForecastList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.ctx).inflate(R.layout.item_forecast, parent, false)
        return ViewHolder(view, itemClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int)  {
        holder.bindForecast(weekForecast[position])
    }

    override fun getItemCount(): Int = weekForecast.size

    class ViewHolder(private val view: View, val itemClick: (Forecast) -> Unit): RecyclerView.ViewHolder(view){
        fun bindForecast(forecast: Forecast?){
            if(forecast != null) {
                with(forecast) {
                    Glide.with(view).load(iconUrl).into(itemView.icon)
                    itemView.date.text = date
                    itemView.description.text = description
                    itemView.maxTemperature.text = "$high"
                    itemView.minTemperature.text = "$low"
                    itemView.setOnClickListener { itemClick(this) }
                }
            }
        }
    }
}