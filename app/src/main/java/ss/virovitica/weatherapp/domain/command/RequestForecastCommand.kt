package ss.virovitica.weatherapp.domain.command

import ss.virovitica.weatherapp.domain.model.ForecastList
import ss.virovitica.weatherapp.domain.mapper.ForecastDataMapper
import ss.virovitica.weatherapp.net.ForecastRequest

class RequestForecastCommand(private val zipCode: String) :
    Command<ForecastList> {
    override fun execute(): ForecastList {
        val forecastRequest = ForecastRequest(zipCode)
        return ForecastDataMapper().convertFromDataModel(forecastRequest.run())
    }
}