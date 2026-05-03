package proyecto;

import java.util.Scanner;

public class Gerente extends Persona {
    private double sueldo;
    private String contraseña;
    Scanner in = new Scanner(System.in);
    
    public Gerente(String nombre, int edad, int codigo, double sueldo, String contraseña) {
        super(nombre, edad, codigo);
        this.sueldo = 2500;
        this.contraseña = "SOYGERENTE";
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = 2500;
    }

    
    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public boolean verificarContraseña(){
        System.out.println("Ingresa la contraseña: ");
        String contra = in.nextLine();
        if (this.contraseña.equals(contra)) {
            System.out.println("Contraseña correcta.");
            return true;
        } else {
            System.out.println("Contraseña incorrecta.");
            return false;
        }
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Sueldo: " + sueldo);
    }
}
