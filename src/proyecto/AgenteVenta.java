package proyecto;

public class AgenteVenta extends Persona {
    private double comisiones;
    private double sueldo;

    public AgenteVenta(String nombre, int edad, int codigo, double comisiones, double sueldo) {
        super(nombre, edad, codigo);
        this.comisiones = comisiones;
        this.sueldo = 2500;
    }

    public double getComisiones() {
        return comisiones;
    }
    
    public void setComisiones(double comisiones) {
        this.comisiones = comisiones;
    }
    
    public double getSueldo() {
        return sueldo;
    }
    
    public void setSueldo(double sueldo) {
        this.sueldo = 2500;
    }

    public void sumarSueldo(){

    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Sueldo: " + sueldo);
        System.out.println("Comisiones obtenidas: " + comisiones);
        sueldo = sueldo + comisiones;
        System.out.println("Sueldo total: " + sueldo);
    }
}
