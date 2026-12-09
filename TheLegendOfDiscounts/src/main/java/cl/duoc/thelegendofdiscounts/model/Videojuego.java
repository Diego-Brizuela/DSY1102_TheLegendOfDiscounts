package cl.duoc.thelegendofdiscounts.model;

import java.time.LocalDate;

public abstract class Videojuego {

    private String codigo;
    private String nombre;
    private double precio;
    private String clasificacion;
    private String genero;
    private String plataforma;
    private String estado;
    private LocalDate fechaLanzamiento;
    private boolean tieneDLC;
    private Proveedor proveedor;

    public Videojuego() {
    }

    public Videojuego(String codigo, String nombre, double precio, String clasificacion, String genero, String plataforma, String estado, LocalDate fechaLanzamiento, boolean tieneDLC, Proveedor proveedor) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setClasificacion(clasificacion);
        setGenero(genero);
        setPlataforma(plataforma);
        setEstado(estado);
        setFechaLanzamiento(fechaLanzamiento);
        setTieneDLC(tieneDLC);
        setProveedor(proveedor);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("El código es obligatorio");
        } else if (codigo.trim().length()!=8){
            throw new IllegalArgumentException("El código debe tener 8 caracteres");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }else if (nombre.trim().length()==0){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<=0){
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        this.precio = precio;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        if (clasificacion == null){
            throw new IllegalArgumentException("La clasificacion es obligatoria");
        }

        if (!clasificacion.equals("E") &&
            !clasificacion.equals("E10+") &&
            !clasificacion.equals("T") &&
            !clasificacion.equals("M") &&
            !clasificacion.equals("AO")){
            throw new IllegalArgumentException("Clasificacion no válida");
        }

        this.clasificacion = clasificacion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null){
            throw new IllegalArgumentException("El género es obligatorio");
        }else if (genero.trim().length()==0) {
            throw new IllegalArgumentException("El género es obligatorio");
        }
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        if (plataforma == null){
            throw new IllegalArgumentException("La plataforma es obligatoria");
        }else if (plataforma.trim().length()==0) {
            throw new IllegalArgumentException("La plataforma es obligatoria");
        }
        this.plataforma = plataforma;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null){
            throw new IllegalArgumentException("El estado es obligatorio");
        } else if (!estado.trim().equals("Pendiente") &&
                !estado.trim().equals("Disponible") &&
                !estado.trim().equals("No Disponible") &&
                !estado.trim().equals("Reservado") &&
                !estado.trim().equals("Vendido")) {
            throw new IllegalArgumentException("El estado no es válido");
        }
        this.estado = estado;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        if (fechaLanzamiento == null) {
            throw new IllegalArgumentException("La fecha de lanzamiento es obligatoria");
        }
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public boolean isTieneDLC() {
        return tieneDLC;
    }

    public void setTieneDLC(boolean tieneDLC) {
        this.tieneDLC = tieneDLC;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        if (proveedor == null) {
            throw new IllegalArgumentException("El proveedor es obligatorio");
        }
        this.proveedor = proveedor;
    }

    public abstract double calcularPrecio();

    @Override
    public String toString() {
        return "Videojuego{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", clasificacion='" + clasificacion + '\'' +
                ", genero='" + genero + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaLanzamiento=" + fechaLanzamiento +
                ", tieneDLC=" + tieneDLC +
                ", proveedor=" + proveedor +
                '}';
    }
}
