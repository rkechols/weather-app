package ss.virovitica.weatherapp.domain.command

interface Command <T>{
    fun execute(): T?
}