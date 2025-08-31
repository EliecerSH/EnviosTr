class Camion (
    private val Marca: String,
    private val Modelo: String,
    private val Patente: String,
    private val Capacidad: Int,
    private val DiaArriendo: Int )


    : TransporteCarga(){
    override fun descripcion(): String {
        return " Marca: $Marca / Modelo: $Modelo/ Patente: $Patente/ Capacidad: $Capacidad t/ Dias de arriendo: ${DiaArriendo}"
    }
    override fun precioRenta(): Int {
        return (DiaArriendo * 100000).toInt()

    }

}