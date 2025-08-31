abstract class TransporteCarga{
    abstract fun descripcion(): String
    open fun precioRenta(): Int = 0
}