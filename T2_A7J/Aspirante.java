//MODELO DE DATOS
public class Aspirante {
    private int folio;
    private String nombre;
    private String primerAp;
    private String segundoAp;
    private byte edad;
    private String direccion;
    private String telefonos;
    private String redesSociales;
    private String carrerasInteres;
    private String escuelaDeProcedencia;
    private String bachillerato;


    public Aspirante() {}


    public Aspirante(int folio, String nombre, String primerAp, String segundoAp, byte edad, 
                    String direccion, String telefonos, String redesSociales, 
                    String carrerasInteres, String escuelaDeProcedencia, String bachillerato) {
        this.folio = folio;
        this.nombre = nombre;
        this.primerAp = primerAp;
        this.segundoAp = segundoAp;
        this.edad = edad;
        this.direccion = direccion;
        this.telefonos = telefonos;
        this.redesSociales = redesSociales;
        this.carrerasInteres = carrerasInteres;
        this.escuelaDeProcedencia = escuelaDeProcedencia;
        this.bachillerato = bachillerato;
    }


    public Aspirante(String nombre, String primerAp, String segundoAp, byte edad, 
                    String direccion, String telefonos, String redesSociales, 
                    String carrerasInteres, String escuelaDeProcedencia, String bachillerato) {
        this.nombre = nombre;
        this.primerAp = primerAp;
        this.segundoAp = segundoAp;
        this.edad = edad;
        this.direccion = direccion;
        this.telefonos = telefonos;
        this.redesSociales = redesSociales;
        this.carrerasInteres = carrerasInteres;
        this.escuelaDeProcedencia = escuelaDeProcedencia;
        this.bachillerato = bachillerato;
    }

    public int getFolio() {
        return folio;
    }

    public void setFolio(int folio) {
        this.folio = folio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerAp() {
        return primerAp;
    }

    public void setPrimerAp(String primerAp) {
        this.primerAp = primerAp;
    }

    public String getSegundoAp() {
        return segundoAp;
    }

    public void setSegundoAp(String segundoAp) {
        this.segundoAp = segundoAp;
    }

    public byte getEdad() {
        return edad;
    }

    public void setEdad(byte edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefonos() {
        return telefonos;
    }

    public void setTelefonos(String telefonos) {
        this.telefonos = telefonos;
    }

    public String getRedesSociales() {
        return redesSociales;
    }

    public void setRedesSociales(String redesSociales) {
        this.redesSociales = redesSociales;
    }

    public String getCarrerasInteres() {
        return carrerasInteres;
    }

    public void setCarrerasInteres(String carrerasInteres) {
        this.carrerasInteres = carrerasInteres;
    }

    public String getEscuelaDeProcedencia() {
        return escuelaDeProcedencia;
    }

    public void setEscuelaDeProcedencia(String escuelaDeProcedencia) {
        this.escuelaDeProcedencia = escuelaDeProcedencia;
    }

    public String getBachillerato() {
        return bachillerato;
    }

    public void setBachillerato(String bachillerato) {
        this.bachillerato = bachillerato;
    }

    @Override
    public String toString() {
        return "Aspirante{" +
                "folio=" + folio +
                ", nombre='" + nombre + '\'' +
                ", primerAp='" + primerAp + '\'' +
                ", segundoAp='" + segundoAp + '\'' +
                ", edad=" + edad +
                ", direccion='" + direccion + '\'' +
                ", telefonos='" + telefonos + '\'' +
                ", redesSociales='" + redesSociales + '\'' +
                ", carrerasInteres='" + carrerasInteres + '\'' +
                ", escuelaDeProcedencia='" + escuelaDeProcedencia + '\'' +
                ", bachillerato='" + bachillerato + '\'' +
                '}';
    }
}