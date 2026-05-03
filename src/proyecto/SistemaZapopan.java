package proyecto;
import java.util.Scanner;

public class SistemaZapopan {
    
    AgenteVenta [] agentes = new AgenteVenta[5];
    Gerente [] gerentes = new Gerente[3];
    Cliente [] clientes = new Cliente[5];
    Automoviles [] autos = new Automoviles[3];
    Venta [] ventas = new Venta [5];

    int arrAgen = 0, arrGere = 0, arrCli = 0, arrAuto = 0, arrVen = 0;
    Scanner in = new Scanner(System.in);

    public void menuPrincipal(){
        int opcion;
        do{
            System.out.println("==============================");
            System.out.println("    Menu principal");
            System.out.println("    1. Acceder Gerente");
            System.out.println("    2. Acceder Agente de Venta");
            System.out.println("    3. Mostrar informcion vehiculos");
            System.out.println("    4. Generar reportes");
            System.out.println("    5. Salir del sistema");
            System.out.println("Seleccione una opción: ");
            opcion=in.nextInt();    
            switch (opcion) {
                case 1:
                    menuGerente();
                    break;
                case 2:
                    menuAgenteVenta();
                    break;
                case 3:
                    autos[arrAuto].mostrarInformacion();
                    break;
                case 4:
                    generarReportes();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
            }
        }while(opcion != 3);
    }

    public void menuGerente(){
        gerentes[arrGere] = new Gerente(null, arrCli, arrAuto, arrAgen, null);
        if (!gerentes[arrGere].verificarContraseña()) {
            System.out.println("No se puede ingresar");
        }else {
            int opcion;
            do{
                System.out.println("==============================");
                System.out.println("    Menu Gerente");
                System.out.println("    1. Registrar Agente de venta");
                System.out.println("    2. Registrar Gerente");
                System.out.println("    3. Registrar Cliente");
                System.out.println("    4. Registrar Vehiculo");
                System.out.println("    5. Realizar venta");
                System.out.println("    6. Modificar o eliminar informacion");
                System.out.println("    7. Mostrar informacion");
                System.out.println("    8. Regresar al menu principal");
                System.out.print("Seleccione una opción: ");
                opcion=in.nextInt();
                switch (opcion) {
                    case 1:
                        if (!gerentes[arrGere - 1].verificarContraseña()) {
                            System.out.println("No se puede ingresar");
                        }else {
                            registrarAgente();
                        }          
                        break;
                    case 2:
                        if (!gerentes[arrGere].verificarContraseña()) {
                            System.out.println("No se puede ingresar");
                        }else {
                            registrarGerente();
                        }
                        break;
                    case 3:
                        registrarCliente();
                        break;
                    case 4:
                        if (!gerentes[arrGere -1].verificarContraseña()) {
                            System.out.println("No se puede ingresar");
                        }else {
                            registrarAuto();
                            //clsautos[arrAuto].mostrarInformacion();
                        break;
                        }
                    case 5:
                        realiarVenta();
                        break;
                    case 6:
                        modificar_o_eliminar();
                        break;
                    case 7:
                        mostrarRegistros();
                        break;
                    case 8:
                        System.out.println("Regresando al menu principal...");
                        menuPrincipal();
                        break;
                }
            }while(opcion != 8);
        }
    }

    public void menuAgenteVenta(){
        int opcion;
        do{
            System.out.println("==============================");
            System.out.println("    Menu Agente");
            System.out.println("    1. Realizar venta");
            System.out.println("    2. Modificar o eliminar informacion");
            System.out.println("    3. Mostrar informacion");
            System.out.println("    4. Regresar al sistema");
            System.out.print("Seleccione una opción: ");
            opcion=in.nextInt();
            switch (opcion) {
                case 1:
                    realiarVenta();
                    registrarCliente();
                    break;
                case 2:
                    modificar_o_eliminar();
                    break;
                case 3:
                    mostrarRegistros();
                    break;
                case 4:
                    System.out.println("Regresando al menu principal...");
                    menuPrincipal();
                    break;
            }
        }while(opcion != 4);
    }

    public void registrarGerente(){
        gerentes[arrGere] = new Gerente(null, arrCli, arrAuto, arrAgen, null);
        if (arrGere >= 3) {
            System.out.println("Ya hay 3 gerentes registrados.");
            return;
        }
        System.out.println("Cual es el nombre del gerente a registrar: ");
        gerentes[arrGere].setNombre(in.next());
        System.out.println("Cual es la edad: ");
        gerentes[arrGere].setEdad(in.nextInt());
        System.out.println("Cual es el codigo: ");
        gerentes[arrGere].setCodigo(in.nextInt());
        gerentes[arrGere].mostrarInformacion();
        arrGere++;
        System.out.println("Gerente registrado");
    }

    public void registrarAgente(){
        agentes[arrAgen] = new AgenteVenta(null, arrGere, arrCli, arrAuto, arrAgen);
        if (arrGere == 0) {
            System.out.println("No exite ningun agente de venat");
            menuGerente();;
        }
        System.out.println("Cual es el nombre del agente de venta a registrar: ");
        agentes[arrAgen].setNombre(in.next());
        System.out.println("Cual es la edad: ");
        agentes[arrAgen].setEdad(in.nextInt());
        System.out.println("Cual es el codigo: ");
        agentes[arrAgen].setCodigo(in.nextInt());
        agentes[arrAgen].setSueldo(arrAgen);
        agentes[arrAgen].mostrarInformacion();
        arrAgen++;
        System.out.println("Agente registrado");
    }

    public void registrarCliente() {
        clientes[arrCli] = new Cliente(null, arrCli, arrAuto, arrAgen, null, null);
        System.out.println("Código cliente: ");
        clientes[arrCli].setCodigo(in.nextInt());
        System.out.println("Nombre: ");
        clientes[arrCli].setNombre(in.next());
        System.out.println("Edad: ");
        clientes[arrCli].setEdad(in.nextInt());
        System.out.println("RFC: ");
        clientes[arrCli].setRfc(in.next());
        System.out.println("Domicilio: ");
        clientes[arrCli].setDomicilio(in.next());
        System.out.println("Teléfono: ");
        clientes[arrCli].setTelefono(in.nextInt());
        clientes[arrCli].mostrarInformacion();
        arrCli++;
        System.out.println("Cliente registrado");
    }

    public void registrarAuto(){
        if (arrGere == 0) {
            System.out.println("No exite ningun agente de venta");
            menuGerente();
        }
        autos[arrAuto] = new Automoviles(null, null, null, 0, 0, null);
        System.out.println("Marca de auto: ");
        autos[arrAuto].setMarca(in.next());
        System.out.println("Modelo: ");
        autos[arrAuto].setModelo(in.next());
        System.out.println("Numero de serie: ");
        autos[arrAuto].setNumeroSerie(in.next());
        System.out.println("Año: ");
        autos[arrAuto].setAño(in.nextInt());
        System.out.println("Precio: ");
        autos[arrAuto].setPrecio(in.nextDouble());
        System.out.println("Tipo de auto:   (Nuevo o seminuevo)");
        autos[arrAuto].setTipo(in.next());
        autos[arrAuto].mostrarInformacion();
        System.out.println("Auto registrado");
        arrAuto++;
    }

    public void realiarVenta(){
        ventas[arrVen] = new Venta(null, arrGere, arrCli, null, arrAuto, null, arrAgen);    
        System.out.println("Folio de la venta: ");
        ventas[arrVen].setNumeroFolio(in.next());
        System.out.println("Codigo del agente o gerente: ");
        ventas[arrVen].setCodigoAgente(in.nextInt());
        System.out.println("Numero de serie del auto vendido: ");
        ventas[arrVen].setNumeroSerieAuto(in.next());
        System.out.println("Cantidad de autos vendidos ");
        ventas[arrVen].setCantidadVendidos(in.nextInt());
        System.out.println("Tipo de pago: (de contado o credito) ");
        ventas[arrVen].setTipoVenta(in.next());
        System.out.println("Plazo a meses: (24 o a 36 meses)");
        ventas[arrVen].setMensualidades(in.nextInt());
        ventas[arrVen].setVentaTotal(calcularventaTotal(ventas[arrVen].getMensualidades(),ventas[arrVen].getTipoVenta(),0,ventas[arrVen].getCantidadVendidos()));
        agregarComisionAgente(arrAgen, arrAuto);
        ventas[arrVen].mostrarInformacion();
        arrVen++;
        System.out.println("Venta realizada con exito");
    }

    public double calcularventaTotal(int mensualidades, String tipoVenta, double ventaTotal, int cantidadVendidos){
        autos[arrAuto] = new Automoviles(tipoVenta, tipoVenta, tipoVenta, mensualidades, cantidadVendidos, tipoVenta);
        double enganche = autos[arrAuto].getPrecio() * .20;//los enganches suelen ser del 10 al 20 % del precio del vehiculo
        if (tipoVenta.equals("credito")) {
            if (mensualidades == 24) {
                ventaTotal = ( enganche - ( autos[arrAuto].getPrecio() + (.10 * autos[arrAuto].getPrecio())) ) / 24;
                return ventaTotal;
            } else if (mensualidades == 36) {
                ventaTotal = ( enganche - ( autos[arrAuto].getPrecio() + (.20 * autos[arrAuto].getPrecio())) ) / 36;
                return ventaTotal;
            } 
        } else if (tipoVenta.equals("contado")) {
            if (cantidadVendidos == 2) {
                ventaTotal = autos[arrAuto].getPrecio() *.85;
                return ventaTotal;
            }else{
                return ventaTotal;
            }     
        }
        return ventaTotal;
    }
    
    public void agregarComisionAgente(int codigo, double precio) {
        agentes[arrAgen] = new AgenteVenta(null, codigo, codigo, codigo, precio);
        double comision = autos[arrAuto].getPrecio() * .10;
        agentes[codigo].setComisiones(comision);
        agentes[codigo].setSueldo(agentes[codigo].getSueldo() + comision);
        System.out.println("Comisión de $" + comision + " añadida al sueldo del agente.");
    }
    
    public void mostrarRegistros() {
        int opcion;
        do {
            System.out.println("Cuales registors quieres ver: ");
            System.out.println("1. Mostrar Gerentes (Informacion disponible solo para gerentes)");
            System.out.println("2. Mostrar Agentes de Venta (Informacion disponible solo para gerentes)");
            System.out.println("3. Mostrar Clientes");
            System.out.println("4. Mostrar Vehículos");
            System.out.println("5. Mostrar Ventas");
            System.out.println("6. Regresar");
            System.out.print("Seleccione una opción: ");
            opcion = in.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Informacion disponible solo para gerentes");
                    if (!gerentes[arrGere - 1].verificarContraseña()) {
                        System.out.println("No se puede ingresar");
                    }else {
                        System.out.println("Registro de GERENTES ");
                        for (int i = 0; i < arrGere; i++) {
                            gerentes[i].mostrarInformacion();
                            System.out.println("---------------------------------");
                        }
                    }          
                    break;
                case 2:
                    System.out.println("Informacion disponible solo para gerentes");
                    if (!gerentes[arrGere - 1].verificarContraseña()) {
                        System.out.println("No se puede ingresar");
                    }else {
                        System.out.println("Registro de Agentes ");
                        for (int i = 0; i < arrAgen; i++) {
                            agentes[i].mostrarInformacion();
                            System.out.println("---------------------------------");
                        }
                    }          
                    break;
                case 3:
                    System.out.println("Registro de Clientes ");
                    for (int i = 0; i < arrCli; i++) {
                        clientes[i].mostrarInformacion();
                        System.out.println("---------------------------------");
                    }
                    break;
                case 4:
                    System.out.println("Registro de Autos ");
                    for (int i = 0; i < arrAuto; i++) {
                        autos[i].mostrarInformacion();
                        System.out.println("---------------------------------");
                    }
                    break;
                case 5:
                    System.out.println("Registro de Ventas ");
                    for (int i = 0; i < arrVen; i++) {
                        ventas[i].mostrarInformacion();
                        System.out.println("---------------------------------");
                    }
                    break;
                case 6:
                    System.out.println("Regresando al menú anterior...");
                    break;
            }
        } while (opcion != 6);
    }

    public void modificar_o_eliminar(){
        int opcion;
        do {
            System.out.println("Cual informacion quieres modificar o eliminar: ");
            System.out.println("1. Agentes de Venta (disponible solo para gerentes)");
            System.out.println("2. Clientes");
            System.out.println("3. Vehículos");
            System.out.println("4. Regresar");
            System.out.print("Seleccione una opción: ");
            opcion = in.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Disponible solo para gerentes");
                    if (!gerentes[arrGere - 1].verificarContraseña()) {
                        System.out.println("No se puede ingresar");
                    }else {
                        System.out.println("Gerentes: ");
                        if (arrAgen == 0) {
                            System.out.println("No hay agentes registrados.");
                            return;
                        }else {
                            System.out.print("Ingrese el codigo del gerente: ");
                            int codigoBus = in.nextInt();
                            for (int i = 0; codigoBus == gerentes[arrGere].getCodigo(); i++){
                                System.out.println("Agente encontrado: " + agentes[i].getNombre());
                                System.out.println("¿Qué deseas hacer?");
                                System.out.println("1. Modificar");
                                System.out.println("2. Eliminar");
                                System.out.print("Opción: ");
                                int opcion2 = in.nextInt();
                                if (opcion2 == 1) {
                                    System.out.println("¿Qué deseas modificar?");
                                    System.out.println("1. Nombre");
                                    System.out.println("2. Codigo");
                                    System.out.println("3. Edad");
                                    System.out.print("Opción: ");
                                    int opcion3 = in.nextInt();
                                    switch (opcion3) {
                                        case 1:
                                            System.out.print("Nuevo nombre: ");
                                            String nuevoNombre = in.nextLine();
                                            agentes[i].setNombre(nuevoNombre);
                                            break;
                                        case 2:
                                            System.out.print("Nuevo codigp: ");
                                            int nuevoCodigo = in.nextInt();
                                            agentes[i].setCodigo(nuevoCodigo);
                                            break;
                                        case 3:
                                            System.out.print("Nueva edad: ");
                                            int nuevaEdad = in.nextInt();
                                            agentes[i].setCodigo(nuevaEdad);
                                            break;
                                    }
                                System.out.println("Informacion modificada");
                                return;
                                } else if (opcion2 == 2) {
                                    agentes[i] = null;
                                    System.out.println("Agente eliminado.");
                                } return;
                            }
                        }
                    }          
                    break;
                case 2:
                    System.out.println("Clientes: ");
                    if (arrCli == 0) {
                        System.out.println("No hay clientes registrados.");
                        return;
                    } else{
                        System.out.print("Ingrese el codigo del cliente: ");
                            int codigoBus = in.nextInt();
                            for (int i = 0; codigoBus == clientes[arrCli].getCodigo(); i++){
                                System.out.println("Cliente encontrado: " + agentes[i].getNombre());
                                System.out.println("¿Qué deseas hacer?");
                                System.out.println("1. Modificar");
                                System.out.println("2. Eliminar");
                                System.out.print("Opción: ");
                                int opcion2 = in.nextInt();
                                if (opcion2 == 1) {
                                    System.out.println("¿Qué deseas modificar?");
                                    System.out.println("1. Nombre");
                                    System.out.println("2. Codigo");
                                    System.out.println("3. Edad");
                                    System.out.println("4. Telefono");
                                    System.out.println("5. Rfc");
                                    System.out.println("6. Dirección");
                                    System.out.print("Opción: ");
                                    int opcion3 = in.nextInt();
                                    switch (opcion3) {
                                        case 1:
                                            System.out.print("Nuevo nombre: ");
                                            String nuevoNombre = in.nextLine();
                                            clientes[i].setNombre(nuevoNombre);
                                            break;
                                        case 2:
                                            System.out.print("Nuevo codigp: ");
                                            int nuevoCodigo = in.nextInt();
                                            clientes[i].setCodigo(nuevoCodigo);
                                            break;
                                        case 3:
                                            System.out.print("Nueva edad: ");
                                            int nuevaEdad = in.nextInt();
                                            clientes[i].setCodigo(nuevaEdad);
                                            break;
                                        case 4:
                                            System.out.print("Nuevo telefono: ");
                                            String nuevoTelefono = in.nextLine();
                                            clientes[i].setNombre(nuevoTelefono);
                                            break;
                                        case 5:
                                            System.out.print("Nuevo rfc: ");
                                            String nuevoRfc = in.next();
                                            clientes[i].setRfc(nuevoRfc);
                                            break;
                                        case 6:
                                            System.out.print("Nueva direccion: ");
                                            String nuevaDire = in.next();
                                            clientes[i].setDomicilio(nuevaDire);
                                            break;
                                    }
                                System.out.println("Informacion modificada");
                                return;
                                } else if (opcion2 == 2) {
                                    clientes[i] = null;
                                    System.out.println("Cliente eliminado.");
                                } return;
                            }
                    }         
                    break;
                case 3:
                    System.out.println("Autos ");
                    if (arrAuto == 0) {
                        System.out.println("No hay autos registrados.");
                        return;
                    }else {
                        System.out.print("Ingrese el Numero de serie del cliente: ");
                            String codigoBus = in.next();
                            for (int i = 0; codigoBus == autos[arrAuto].getNumeroSerie(); i++){
                                System.out.println("Auto encontrado: " + agentes[i].getNombre());
                                System.out.println("¿Qué deseas hacer?");
                                System.out.println("1. Modificar");
                                System.out.println("2. Eliminar");
                                System.out.print("Opción: ");
                                int opcion2 = in.nextInt();
                                if (opcion2 == 1) {
                                    System.out.println("¿Qué deseas modificar?");
                                    System.out.println("1. Nombre");
                                    System.out.println("2. Codigo");
                                    System.out.println("3. Edad");
                                    System.out.println("4. Telefono");
                                    System.out.println("5. Rfc");
                                    System.out.println("6. Dirección");
                                    System.out.print("Opción: ");
                                    int opcion3 = in.nextInt();
                                    switch (opcion3) {
                                        case 1:
                                            System.out.print("Nueva marca: ");
                                            String nuevaMarca = in.nextLine();
                                            autos[i].setMarca(nuevaMarca);
                                            break;
                                        case 2:
                                            System.out.print("Nuevo modelo: ");
                                            String nuevoModelo = in.nextLine();
                                            autos[i].setModelo(nuevoModelo);
                                            break;
                                        case 3:
                                            System.out.print("Nuevo Numero de serie: ");
                                            String nuevoNumero = in.nextLine();
                                            autos[i].setNumeroSerie(nuevoNumero);
                                            break;
                                        case 4:
                                            System.out.print("Nuevo año: ");
                                            int nuevoAño = in.nextInt();
                                            autos[i].setAño(nuevoAño);
                                            break;
                                        case 5:
                                            System.out.print("Nuevo precio: ");
                                            int nuevoPrecio = in.nextInt();
                                            autos[i].setPrecio(nuevoPrecio);
                                            break;
                                        case 6:
                                            System.out.print("Nuevo tipo (Nuevo o seminuevo) ");
                                            String nuevoTipo = in.next();
                                            autos[i].setTipo(nuevoTipo);
                                            break;
                                    }
                                System.out.println("Informacion modificada");
                                return;
                                } else if (opcion2 == 2) {
                                    autos[i] = null;
                                    System.out.println("Auto eliminado.");
                                } return;
                            }
                    }
                    break;
                case 4:
                    System.out.println("Regresando al menú anterior...");
                    break;
            }
        } while (opcion != 4);
    }
                                    
    public void generarReportes(){
        int ventasCredito = 0;
        int ventasContado = 0;
        double montoTotalVentas = 0;
        int totalVentas = arrVen;

        for (int i = 0; i < arrVen; i++) {
            if (ventas[i].getTipoVenta().equals("credito")) {
                ventasCredito++;
            } else if (ventas[arrVen].getTipoVenta().equals("contado")) {
                ventasContado++;
            }
            montoTotalVentas += ventas[i].getVentaTotal();
        }

        System.out.println("Clientes registrados: ");
        for (int i = 0; i < arrCli; i++) {
            clientes[i].mostrarInformacion();
        }

        System.out.println("Agentes de Venta registrados: ");
        for (int i = 0; i < arrAgen; i++) {
            agentes[i].mostrarInformacion();
        }

        System.out.println("Gerentes registrados: ");
        for (int i = 0; i < arrGere; i++) {
            gerentes[i].mostrarInformacion();
        }
        
        System.out.println("Reporte General");
        System.out.println("Total de ventas realizadas: " + totalVentas);
        System.out.println("Ventas a crédito: " + ventasCredito);
        System.out.println("Ventas de contado: " + ventasContado);
        System.out.println("Monto total en pesos de todas las ventas: $" + montoTotalVentas);
    }
}
