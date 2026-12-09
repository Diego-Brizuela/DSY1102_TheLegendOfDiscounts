package cl.duoc.thelegendofdiscounts.model;

import java.time.LocalDate;

public class Individual extends Videojuego implements Descontable {

    private int horasJuego;
    private String tipoCampana;

    public Individual() {
    }

    public Individual(String codigo, String nombre, double precio, String clasificacion, String genero, String plataforma, String estado, LocalDate fechaLanzamiento, boolean tieneDLC, Proveedor proveedor, int horasJuego, String tipoCampana) {
        super(codigo, nombre, precio, clasificacion, genero, plataforma, estado, fechaLanzamiento, tieneDLC, proveedor);
        setHorasJuego(horasJuego);
        setTipoCampana(tipoCampana);
    }

    public int getHorasJuego() {
        return horasJuego;
    }

    public void setHorasJuego(int horasJuego) {
        if (horasJuego <= 0){
            throw new IllegalArgumentException("Las horas de juego deben ser mayores que 0");
        }
        this.horasJuego = horasJuego;
    }

    public String getTipoCampana() {
        return tipoCampana;
    }

    public void setTipoCampana(String tipoCampana) {
        if (tipoCampana == null){
            throw new IllegalArgumentException("El tipo de campaña debe ser obligatorio");
        } else if (!tipoCampana.equals("Lineal") &&
                    !tipoCampana.equals("No Lineal")) {
            throw new IllegalArgumentException("El tipo de campaña no es válido");
        }
        this.tipoCampana = tipoCampana;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        if (porcentaje <0 ||  porcentaje > 100){
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double total = calcularPrecio();
        return total - (total * porcentaje/100);
    }

    @Override
    public double calcularPrecio() {
        double total = getPrecio();

        if(horasJuego >= 30){
            total += getPrecio() * 0.10;
        }

        if(tipoCampana.equals("No Lineal")){
            total += 5000;
        }
        return total;
    }

    @Override
    public String toString() {
        return super.toString() + "Individual{" +
                "horasJuego=" + horasJuego +
                ", tipoCampana='" + tipoCampana + '\'' +
                '}';
    }
}
