package cl.duoc.thelegendofdiscounts.model;

public class Proveedor {

    private int idProveedor;
    private String nombre;
    private String correo;
    private String telefono;
    private String tipo;
    private boolean activo;

    public Proveedor() {
    }

    public Proveedor(int idProveedor, String nombre, String correo, String telefono, String tipo, boolean activo) {
        setIdProveedor(idProveedor);
        setNombre(nombre);
        setCorreo(correo);
        setTelefono(telefono);
        setTipo(tipo);
        setActivo(activo);
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        if (idProveedor <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que 0");
        }
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        } else if (nombre.trim().length()==0) {
            throw new IllegalArgumentException("El nombre no debe estar vacío");
        }
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null) {
            throw new IllegalArgumentException("El correo es obligatorio");
        } else if (correo.trim().length()==0) {
            throw new IllegalArgumentException("El correo no debe estar vacío");
        }
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }else if (telefono.trim().length()==0) {
            throw new IllegalArgumentException("El teléfono no debe estar vacío");
        }
        this.telefono = telefono;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo es obligatorio");
        }else if (!tipo.equals("Nacional") &&
                  !tipo.equals("Internacional")){
            throw new IllegalArgumentException("El tipo no es válido");
        }
        this.tipo = tipo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "idProveedor=" + idProveedor +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", tipo='" + tipo + '\'' +
                ", activo=" + activo +
                '}';
    }
}
