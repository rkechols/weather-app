package ss.virovitica.weatherapp.domain.command

import ss.virovitica.weatherapp.net.ReverseGeocodeRequest

class RequestReverseGeocodeCommand(private val latitude: Double, private val longitude: Double): Command<Long> {
    override fun execute(): Long? {
        val request = ReverseGeocodeRequest(latitude, longitude)
        return request.run()
    }
}