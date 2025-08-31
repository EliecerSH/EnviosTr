class Dron (
    private val Marca: String,
    private val Modelo: String,
    private val Capacidad: Int,
    private val DiaArriendo: Int )


    : TransporteCarga(){
    override fun descripcion(): String {
        return " Marca: $Marca / Modelo: $Modelo/ Capacidad: $Capacidad kg/ Precio de arriendo: $DiaArriendo"
    }
    override fun precioRenta(): Int {
        return (DiaArriendo * 10000).toInt()

    }

}