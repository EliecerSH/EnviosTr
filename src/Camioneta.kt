class Camioneta (
    private val Marca: String,
    private val Modelo: String,
    private val Patente: String,
    private val Capacidad: Int,
    private val DiaArriendo: Int )


    : TransporteCarga(){
    override fun descripcion(): String {
        return " Marca: $Marca / Modelo: $Modelo/ Patente: $Patente/ Capacidad: $Capacidad kg/ Precio de arriendo: $DiaArriendo"
    }
    override fun precioRenta(): Int {
        return (DiaArriendo * 40000).toInt()

    }

}