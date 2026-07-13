package ec.espol.edu.model;

/* Represeta una entidad del sistema con un ID único */
public abstract class Entidad {
    protected String codigo;

    public String getCodigo(){
        return this.codigo;
    }

    public void setCodigo (String codigo){
        this.codigo = codigo;
    }

    public abstract String toStringResumen();
}
