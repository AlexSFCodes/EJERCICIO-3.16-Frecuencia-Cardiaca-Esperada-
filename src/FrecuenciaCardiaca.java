
public class FrecuenciaCardiaca {
   /** Atributos de la clase */
    private String nombre;
    private String apellido;
    private int dia;
    private int mes;
    private int anio;

    /** Constructor de la clase */
    public FrecuenciaCardiaca(String nombre, String apellido, int dia, int mes, int anio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // GETTERS Y SETTERS
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getDia() { return dia; }
    public void setDia(int dia) { this.dia = dia; }

    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    /** Metodos del programador */
    public int calcularEdad(int anioActual, int mesActual, int diaActual){
        int edad = anioActual - anio;
        if(mesActual < mes || (mesActual == mes && diaActual < dia)){
            edad--;
        }
        return edad;
    }
    public int calcularFrecuenciaCardiacaMaxima(int edad){
        return 220-edad;
    }
    public void frecuenciaCardiacaEsperada(int fMaxima){
        System.out.println("Su frecuencia cardiaca maxima es: " + fMaxima + " latidos por minuto");
        System.out.println("Su frecuencia cardiaca esperada tiene un rango entre: "
                + (fMaxima*0.50) + " y " + (fMaxima*0.85) + " latidos por minuto");
    }
    public void infoPersonal(){
        System.out.println("Nombre: " + nombre + " Apellido: " +  apellido);
        System.out.println("Fecha de nacimiento: " + dia  +"/" + mes  + "/" + anio );
    }
}