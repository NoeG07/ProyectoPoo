package proyecto;

public class Venta {
    private String numeroFolio;
    private int cantidadVendidos;
    private int codigoAgente;
    private String numeroSerieAuto;
    private double ventaTotal;
    private String tipoVenta;
    private int mensualidades;

    public Venta(String numeroFolio, int cantidadVendidos, int codigoAgente, String numeroSerieAuto, double ventaTotal,String tipoVenta, int mensualidades) {
        this.numeroFolio = numeroFolio;
        this.cantidadVendidos = cantidadVendidos;
        this.codigoAgente = codigoAgente;
        this.numeroSerieAuto = numeroSerieAuto;
        this.ventaTotal = ventaTotal;
        this.tipoVenta = tipoVenta;
        this.mensualidades = mensualidades;
    }
    
    public String getNumeroFolio() {
        return numeroFolio;
    }
    public void setNumeroFolio(String numeroFolio) {
        this.numeroFolio = numeroFolio;
    }
    public int getCantidadVendidos() {
        return cantidadVendidos;
    }
    public void setCantidadVendidos(int cantidadVendidos) {
        this.cantidadVendidos = cantidadVendidos;
    }
    public int getCodigoAgente() {
        return codigoAgente;
    }
    public void setCodigoAgente(int codigoAgente) {
        this.codigoAgente = codigoAgente;
    }
    public String getNumeroSerieAuto() {
        return numeroSerieAuto;
    }
    public void setNumeroSerieAuto(String numeroSerieAuto) {
        this.numeroSerieAuto = numeroSerieAuto;
    }
    public double getVentaTotal() {
        return ventaTotal;
    }
    public void setVentaTotal(double ventaTotal) {
        this.ventaTotal = ventaTotal;
    }
    public String getTipoVenta() {
        return tipoVenta;
    }
    public void setTipoVenta(String tipoVenta) {
        this.tipoVenta = tipoVenta;
    }
    public int getMensualidades() {
        return mensualidades;
    }
    public void setMensualidades(int mensualidades) {
        this.mensualidades = mensualidades;
    }
    
    public void mostrarInformacion() {
        System.out.println("Folio: " + numeroFolio);
        System.out.println("Agente: " + codigoAgente);
        System.out.println("Auto vendido (serie): " + numeroSerieAuto);
        System.out.println("Cantidad vehículos: " + cantidadVendidos);
        System.out.println("Plazo: " + mensualidades);
        System.out.println("Venta total: $" + ventaTotal);
    }
}
