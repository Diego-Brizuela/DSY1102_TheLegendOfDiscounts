package cl.duoc.thelegendofdiscounts.model;

import java.time.LocalDate;

public class Multijugador extends Videojuego implements Descontable{

    private String modalidad;
    private int cantidadJugadores;

    public Multijugador() {
    }

    public Multijugador(String codigo, String nombre, double precio, String clasificacion, String genero, String plataforma, String estado, LocalDate fechaLanzamiento, boolean tieneDLC, Proveedor proveedor, String modalidad, int cantidadJugadores) {
        super(codigo, nombre, precio, clasificacion, genero, plataforma, estado, fechaLanzamiento, tieneDLC, proveedor);
        setModalidad(modalidad);
        setCantidadJugadores(cantidadJugadores);
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        if(modalidad == null){
            throw new IllegalArgumentException("La modalidad es obligatoria");
        } else if (!modalidad.equals("Online") &&
                    !modalidad.equals("Presencial")) {
            throw new IllegalArgumentException("La modalidad no es válida");
        }
        this.modalidad = modalidad;
    }

    public int getCantidadJugadores() {
        return cantidadJugadores;
    }

    public void setCantidadJugadores(int cantidadJugadores) {
        if (cantidadJugadores < 2){
            throw new IllegalArgumentException("Debe haber al menos 2 jugadores");
        }
        this.cantidadJugadores = cantidadJugadores;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100){
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double total = calcularPrecio();
        return total - (total * porcentaje/100);
    }

    @Override
    public double calcularPrecio() {
        double total = getPrecio();

        if (modalidad.equals("Online")){
            total += getPrecio() * 0.10;
        }

        if (cantidadJugadores >=8){
            total += 3000;
        }

        return total;
    }

    @Override
    public String toString() {
        return super.toString() + "Multijugador{" +
                "modalidad='" + modalidad + '\'' +
                ", cantidadJugadores=" + cantidadJugadores +
                '}';
    }
}
