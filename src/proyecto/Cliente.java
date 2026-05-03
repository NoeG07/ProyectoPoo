package proyecto;

public class Cliente extends Persona{
    private int telefono;
    private String rfc;
    private String domicilio;

    public Cliente(String nombre, int edad, int codigo, int telefono, String rfc, String domicilio) {
        super(nombre, edad, codigo);
        this.telefono = telefono;
        this.rfc = rfc;
        this.domicilio = domicilio;
    }

    public int getTelefono() {
        return telefono;
    }
    
    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
    
    public String getRfc() {
        return rfc;
    }
    
    public void setRfc(String rfc) {
        this.rfc = rfc;
    }
    
    public String getDomicilio() {
        return domicilio;
    }
    
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("RFC" + rfc);
        System.out.println("Domicilio" + domicilio);
        System.out.println("Telefono: " + telefono);
    }
}
