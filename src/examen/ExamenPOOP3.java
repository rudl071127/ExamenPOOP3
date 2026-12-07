package examen;

import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.LinkedHashMap;
import java.util.Scanner;

//Interfaz Vacunable 
interface Vacunable {
    String aplicarVacuna() throws VacunaNoAplicableException; // Este metodo puede lanzar una Exepcion propia de la vete
    boolean estaVacunado(); // Metodos de la interfaz
}

// interfaz Hospitalizable
interface Hospitalizable {
    void internar(); // Metodos de la interfaz
    void darDeAlta();
    boolean estaInternado();
}

// Clase VacunaNoaplicableException propia de excepciones de la veterinaria
// Se extiende de exception que es la clase padre
// Crear una excepcion y la usamos para una excepcion propia del proyceto
class VacunaNoAplicableException extends Exception {
    public VacunaNoAplicableException(String mensaje) {
        super(mensaje);
    }
}

// Clase animalDuplicadoExpetion propias de las excepciones de la veterinaria
// Creamos la excepcion y la usamos a la hora de registrar pacientes
class AnimalDuplicadoException extends Exception {
    public AnimalDuplicadoException(String id) { // Metodo de la clase Excepcion que creamos
        super("Ya existe un animal con ID: " + id);
    }
}

// Excepcion para cuando se busca un animal que no esta registrado
class AnimalNoRegistradoException extends Exception {
    public AnimalNoRegistradoException(String id) { // Metodo de la clase Excepcion que creamos
        super("No existe un animal registrado con ID: " + id);
    }
}

// Excepcion para cuando el animal ya tiene una cita ese dia
class CitaDuplicadaException extends Exception {
    public CitaDuplicadaException(String id, String fecha) {
        super("El animal " + id + " ya tiene una cita el " + fecha);
    }
}

// Clase Animal Padre(Abstrac)
abstract class Animal {
    // Atributos de la clase padre(Abstrac)
    private String id;
    private String nombre;
    private int edad;
    private double peso;
    private String duenoNom;
    private String telefono;

    // Constructor de la clase padre
    public Animal(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        if (nombre == null || nombre.trim().isEmpty()) { // Se revisa si el nombre esta null o vacio
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (edad < 0) { // Se revisa que la edad que ingreso no sea 0
            throw new IllegalArgumentException("La edad no puede ser menor a 0");
        }
        if (peso <= 0) { // Se revisa que el peso no sea menor a 0
            throw new IllegalArgumentException("El peso no puede ser menor a 0");
        }
        if (duenoNom == null || duenoNom.trim().isEmpty()) { // Se revisa si el nombre del dueño esta null o vacio
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        if (telefono == null || telefono.trim().isEmpty()) { // Se revisa si el telefono del dueño esta null o vacio
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.id = id; // Si todo se ingreso correctamente se crea el objeto
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.duenoNom = duenoNom;
        this.telefono = telefono;
    }

    // Setter de los atributos de la clase
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) { // Igual se revisa que el nomnre no este null o vacia
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 0) { // Se revisa que la edad que ingreso no sea 0
            throw new IllegalArgumentException("La edad no puede ser menor a 0");
        }
        this.edad = edad;
    }

    public void setPeso(double peso) {
        if (peso <= 0) { // Se revisa que el peso del perro no sea menor 0
            throw new IllegalArgumentException("El peso no puede ser menor a 0");
        }
        this.peso = peso;
    }

    public void setDuenoNom(String duenoNom) {
        if (duenoNom == null || duenoNom.trim().isEmpty()) { // Se revisa si el nombre del dueño esta null o vacio
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        this.duenoNom = duenoNom;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) { // Se revisa si el telefono del dueño esta null o vacio
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        this.telefono = telefono;
    }

    // Getter de los atributos de la clase
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public String getDuenoNom() {
        return duenoNom;
    }

    public String getTelefono() {
        return telefono;
    }

    // Metodos abtractos de la clase padre
    public abstract String emitirSonido();

    public abstract double calcularCostoConsulta(); // Calcula solo el costo de la consulta

    public abstract String especie();

    public abstract double calcularTotal(); // Calcula el total, extras + costo de la consulta

    public String toString() { // Metodo abstracto de la clase padre que va a retornar un String
        return "Id: " + id + ". Especie: " + especie() + ". Nombre: " + nombre + ". Edad: " + edad + ". Peso: " + peso
                + "kg. Dueño: " + duenoNom;
    }
}

// Clase Perro hija de Animal con interfaz Vacunable y Hospitalizable
class Perro extends Animal implements Vacunable, Hospitalizable {
    // Atributos de la clase Perro-hija
    private boolean vacunado; // Estos atributos nos van a ayudar para usar las interfaces
    private boolean internado;

    // Construtor de la clase hija
    public Perro(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        super(id, nombre, edad, peso, duenoNom, telefono);
    }

    // Metodos que hereda de la clase padre
    @Override
    public String emitirSonido() {
        return "Gua-Gua"; // Regresa un String del sonido que hace el perro
    }

    @Override
    public String especie() {
        return "Perro"; // Regresa un String de la especie del perro
    }

    @Override
    public double calcularCostoConsulta() {
        double costo = 300; // $300 es el costo fijo por perro
        if (getPeso() > 30) { // Pero si el perro es muy grande pesa mas 30Kg
            costo += 100; // Se suman $100 mas
        }
        return costo;
    }

    @Override
    public double calcularTotal() {
        double total = calcularCostoConsulta(); // Es el costo de la consulta
        if (vacunado) {// Si se vacuno se suman $250 como extra
            total += 250;
        }
        if (internado) { // Si esta internado se suman $600
            total += 600;
        }
        return total;
    }

    // Metodos que debe implementar por la interfaz Vacunable
    @Override
    public String aplicarVacuna() throws VacunaNoAplicableException { // Este metdo puede mandar la Excepcion que
                                                                      // creamos propia de la veterinaria
        if (vacunado) { // Si esta vacunado no se puede volver a vacunar
            throw new VacunaNoAplicableException(getNombre() + " ya esta vacunado.");
        }
        vacunado = true; // Si aun no esta vacunado se vacuna y se pone true la varible de vacunado
        return "Vacuna anti rabia aplicada a " + getNombre(); // Y le devolvemos el String del metodo
    }

    @Override
    public boolean estaVacunado() { // Este metodo solo regresa si esta vacunado o no
        return vacunado;
    }

    // Metodos que debe implementar por la interfaz Hozpitalizable
    @Override
    public void internar() { // Metodo para internar
        internado = true; // Se pone true internado. Porque esta internado
        System.out.println(getNombre() + " esta internado.");
    }

    @Override
    public void darDeAlta() { // Metodo para dar de alta
        internado = false; // Se pone false internado. Porque ya esta dado de alta
        System.out.println(getNombre() + " esta dado de alta.");
    }

    @Override
    public boolean estaInternado() { // Metodo para regresar si esta internado o no
        return internado;
    }
}

// Clase Gato hija de Animal con interfaz Vacunable y Hospitalizable
class Gato extends Animal implements Vacunable, Hospitalizable {
    // Atributos de la clase Gato-hija
    private boolean vacunado; // Estos atributos nos van a ayudar para usar las interfaces
    private boolean internado;

    // Construtor de la clase hija
    public Gato(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        super(id, nombre, edad, peso, duenoNom, telefono);
    }

    // Metodos que hereda de la clase padre
    @Override
    public String emitirSonido() {
        return "Miau-Miau"; // Regresa un String del sonido que hace el gato
    }

    @Override
    public String especie() {
        return "Gato"; // Regresa un String del tipo de animal
    }

    @Override
    public double calcularCostoConsulta() {
        double costo = 250; // $250 es el costo fijo por gato
        if (getPeso() > 7) { // Pero si el gato es muy grande pesa mas 7Kg
            costo += 50; // Se suman $50 mas
        }
        return costo;
    }

    @Override
    public double calcularTotal() {
        double total = calcularCostoConsulta(); // Es el costo de la consulta
        if (vacunado) {// Si se vacuno se suman $200 como extra
            total += 200;
        }
        if (internado) { // Si esta internado se suman $500
            total += 500;
        }
        return total;
    }

    // Metodos que debe implementar por la interfaz Vacunable
    @Override
    public String aplicarVacuna() throws VacunaNoAplicableException { // Este metdo puede mandar la Excepcion que
                                                                      // creamos propia de la veterinaria
        if (vacunado) { // Si esta vacunado no se puede volver a vacunar
            throw new VacunaNoAplicableException(getNombre() + " ya esta vacunado.");
        }
        vacunado = true; // Si aun no esta vacunado se vacuna y se pone true la varible de vacunado
        return "Vacuna anti rabia aplicada a " + getNombre(); // Y le devolvemos el String del metodo
    }

    @Override
    public boolean estaVacunado() { // Este metodo solo regresa si esta vacunado o no
        return vacunado;
    }

    // Metodos que debe implementar por la interfaz Hozpitalizable
    @Override
    public void internar() { // Metodo para internar
        internado = true; // Se pone true internado. Porque esta internado
        System.out.println(getNombre() + " esta internado.");
    }

    @Override
    public void darDeAlta() { // Metodo para dar de alta
        internado = false; // Se pone false internado. Porque ya esta dado de alta
        System.out.println(getNombre() + " esta dado de alta.");
    }

    @Override
    public boolean estaInternado() { // Metodo para regresar si esta internado o no
        return internado;
    }
}

// Clase Ave hija de Animal con interfaz Vacunable
class Ave extends Animal implements Vacunable {
    // Atributos de la clase Ave-Hija
    private boolean vacunado; // Estos atributos nos van a ayudar para usar las interfaces

    public Ave(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        super(id, nombre, edad, peso, duenoNom, telefono);
    }

    // Metodos que hereda de las clase Padre-Animal
    @Override
    public String emitirSonido() {
        return "Pio pio";
    }

    @Override
    public String especie() { // Se regresa el tipo que es el animal
        return "Ave";
    }

    @Override
    public double calcularCostoConsulta() {
        double costo = 400; // $400 es el costo fijo por Ave
        if (getPeso() > 15) { // Pero si la ave esta muy garnde pesa mas de 15Kg
            costo += 50; // Se suman $50 mas
        }
        return costo;
    }

    @Override
    public double calcularTotal() {
        double total = calcularCostoConsulta(); // Es el costo de la consulta
        if (vacunado) { // Si se vacuno se suman $300 como extra
            total += 300;
        }
        return total;
    }

    // Metodos de la interfaz Vacunable
    @Override
    public String aplicarVacuna() throws VacunaNoAplicableException { // Este metdo puede mandar la Excepcion que
                                                                      // creamos propia de la veterinaria
        if (vacunado) { // Si esta vacunado no se puede volver a vacunar
            throw new VacunaNoAplicableException(getNombre() + " ya esta vacunado.");
        }
        vacunado = true; // Si aun no esta vacunado se vacuna y se pone true la varible de vacunado
        return "Vacuna anti Gumboro aplicada a " + getNombre(); // Y le devolvemos el String del metodo
    }

    @Override
    public boolean estaVacunado() { // Este metodo solo regresa si esta vacunado o no
        return vacunado;
    }
}

// Clase Reptil hija de Animal con interfaz Hospitalizable
class Reptil extends Animal implements Hospitalizable {
    // Atributos de la clase Reptil-hija
    private boolean internado; // Estos atributos nos van a ayudar para usar las interfaces

    // Construtor de la clase hija
    public Reptil(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        super(id, nombre, edad, peso, duenoNom, telefono);
    }

    // Metodos que hereda de la clase padre
    @Override
    public String emitirSonido() {
        return "SSS-SSS"; // Regresa un String del sonido que hace el Reptil
    }

    @Override
    public String especie() {
        return "Reptil"; // Regresa un String de la especie que es el animal
    }

    @Override
    public double calcularCostoConsulta() {
        double costo = 500; // $500 es el costo fijo por Reptil
        if (getPeso() > 50) { // Pero si el reptil es muy grande pesa mas 50Kg
            costo += 200; // Se suman $200 mas
        }
        return costo;
    }

    @Override
    public double calcularTotal() {
        double total = calcularCostoConsulta(); // Es el costo de la consulta
        if (internado) { // Si esta internado se suman $700
            total += 700;
        }
        return total;
    }

    // Metodos que debe implementar por la interfaz Hozpitalizable
    @Override
    public void internar() { // Metodo para internar
        internado = true; // Se pone true internado. Porque esta internado
        System.out.println(getNombre() + " esta internado.");
    }

    @Override
    public void darDeAlta() { // Metodo para dar de alta
        internado = false; // Se pone false internado. Porque ya esta dado de alta
        System.out.println(getNombre() + " esta dado de alta.");
    }

    @Override
    public boolean estaInternado() { // Metodo para regresar si esta internado o no
        return internado;
    }
}

// Clase Cita (Para hacer las citas obvio)
class Cita {
    // Atributos de la clase Cita
    private String animalId;
    private String fecha;
    private String motivo;

    // Constructor de la clase
    public Cita(String animalId, String fecha, String motivo) {
        this.animalId = animalId;
        this.fecha = fecha;
        this.motivo = motivo;
    }

    // Getters
    public String getAnimalId() {
        return animalId;
    }

    public String getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    // Metodo de la clase
    public String informacionCita() {
        return "Fecha: " + fecha + ". Animal Id: " + animalId + ". Motivo de consulta: " + motivo;
    }
}

public class ExamenPOOP3 {
    public static void main(String[] args) {
        // Colecctions que vamos a estar usando las declaramos here
        HashMap<String, String> duenos = new HashMap<>(); // telefonos de los dueños
        HashSet<String> idRegistrados = new HashSet<>(); // Para no repetir Id´s
        LinkedHashMap<String, Animal> pacientes = new LinkedHashMap<>(); // orden de registro
        LinkedHashMap<String, Cita> saleEspera = new LinkedHashMap<>(); // Orden de llegada de pacientes

        Scanner sc = new Scanner(System.in);
        int opcion = 0; // Varibles para el while

        while (opcion != 8) {
            System.out.println("==== Clinica Veterinaria ===="); // Menu principal
            System.out.println("1. Registrar animal");
            System.out.println("2. Agendar cita");
            System.out.println("3. Atender siguiente cita agendada");
            System.out.println("4. Aplicar vacuna");
            System.out.println("5. Internar/Dar de alta");
            System.out.println("6. Ver informacion de paciente");
            System.out.println("7. Total a pagar de paciente");
            System.out.println("8. Salir");
            System.out.print("Ingresa la opción que desees: ");

            try { // Este try atrapa los errores de todas la opciones del m
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        try { // Registramos los datos del paciente
                            System.out.print("Tipo (1-Perro, 2-Gato, 3-Ave, 4-Reptil): ");
                            int tipo = sc.nextInt();
                            System.out.print("ID: ");
                            String id = sc.next();
                            System.out.print("Nombre: ");
                            String nombre = sc.next();
                            System.out.print("Edad: ");
                            int edad = sc.nextInt();
                            System.out.print("Peso (en Kg): ");
                            double peso = sc.nextDouble();
                            System.out.print("Telefono del dueño: ");
                            String telefono = sc.next();
                            System.out.print("Nombre del dueño:");
                            String nombreDueno = sc.next();

                            try { // Se usa el try catch ya que si exite un id repetido va a mandar una Excepcion
                                if (idRegistrados.contains(id)) { // Evalua que no haya un id repetido
                                    throw new AnimalDuplicadoException(id); // Si esta repetido el id le manda la
                                                                            // excepcion
                                }
                            } catch (AnimalDuplicadoException e) { // y esta es la excepcion que utiliza el catch
                                System.out.println("Error: " + e.getMessage());
                                break; // sale del case y no registra nigun animal
                            }

                            switch (tipo) { // Apartir del tipo de animal que ingreso el hacemos un Switch
                                case 1: // Guarmos directamnete en la lista LinkedHasMap-pacientes y creamos el objeto
                                    pacientes.put(id, new Perro(id, nombre, edad, peso, nombreDueno, telefono));
                                    System.out.println("Registrado: " + nombre);
                                    break;
                                case 2: // Para ir guardando quien se registro primero con ayuda del Id
                                    pacientes.put(id, new Gato(id, nombre, edad, peso, nombreDueno, telefono));
                                    System.out.println("Registrado: " + nombre);
                                    break;
                                case 3:
                                    pacientes.put(id, new Ave(id, nombre, edad, peso, nombreDueno, telefono));
                                    System.out.println("Registrado: " + nombre);
                                    break;
                                case 4:
                                    pacientes.put(id, new Reptil(id, nombre, edad, peso, nombreDueno, telefono));
                                    System.out.println("Registrado: " + nombre);
                                    break;
                                default:
                                    System.out.println("Error: Opcion invalida...");
                                    break;
                            }
                            if (pacientes.containsKey(id)) { // solo si el animal sí se registró
                                idRegistrados.add(id); // Se añade su id en la lista de idRegistrados
                                duenos.put(telefono, nombreDueno);//Guardamos el telefo y nombre del dueño en nuestra lista
                            }
                            break;
                        } catch (InputMismatchException e) { //Esta excepcion si ingresa letras en vez de numero
                            System.out.println("Error: debes escribir un numero valido"); //Lo cacha
                            sc.nextLine(); // limpia lo que quedó mal escrito
                        }
                        break;

                    case 2: //Agendar cita para atendender al animal
                        System.out.print("Id del animal: ");
                        String idAnimal = sc.next();
                        System.out.print("Fecha de cita (dd/mm/aaaa): ");
                        String fecha = sc.next();
                        System.out.print("Motivo: ");
                        String motivo = sc.next();
                        //Si el animal no existe en la lista pacientes(Ya se registro)
                        if (! pacientes.containsKey(idAnimal)){ 
                            throw new AnimalNoRegistradoException(idAnimal); //Manda la excpecion
                        }
                        String claveCita = idAnimal + "|" + fecha; //Creamos una clave unica fecha + id
                        //Si ya tiene cita le mandamos una excepcion
                        if(saleEspera.containsKey(claveCita)){
                            throw new CitaDuplicadaException(idAnimal, fecha);
                        }
                        //Si no entra en el if, lo añade a la lista de espera y crea el nuevo objeto de Cita
                        saleEspera.put(claveCita, new Cita(idAnimal, fecha, motivo));
                        System.out.println("Cita agendada para " + fecha);
                        break;
                    case 3:
                        //Revisamos si tenemos algo en nuestra lista
                        if (saleEspera.isEmpty()) { //Si no hay citas en espera da un break
                            System.out.println("No hay citas en espera");
                            break;
                        }
                        // La primera entrada del LinkedHashMap es la cita mas antigua
                        // buscamos, guardamos y Keyset devuelve todas las claves en orden de llegada
                        //iterator y next toma la primera clave osea la mas antigua
                        String claveSig = saleEspera.keySet().iterator().next();
                        //Lo guardamos en una varible temp, y eliminamos la cita que encontramos
                        Cita siguiente = saleEspera.remove(claveSig);
                        //Creamos otra varible temp para guardar el paciente-animal
                        //Y lo buscamos en el en mapa "pacientes"
                        Animal enAtencion = pacientes.get(siguiente.getAnimalId()); 
                        //Y mostramos la info de la cita
                        System.out.println("Atendiendo: " + siguiente.informacionCita());
                        //Mostramos el nombre del animal y mostramos el sonido que hace
                        System.out.println(enAtencion.getNombre() + " dice: " + enAtencion.emitirSonido());
                        break;
                    case 4: //Aplicar vacuna
                        System.out.print("Id del animal: ");
                        String idVac = sc.next(); //Le pedimos el Id del animal
                        //Buscamos al animal-paciente en nuestra lista pacientes y lo guaramos en una varible temp
                        Animal vacunando = pacientes.get(idVac); 
                        //Si no encontramos al paciente, no se registro al animal
                        if (vacunando == null) {
                            throw new AnimalNoRegistradoException(idVac); //Le mandamos esta excepcion
                        }
                        //Como reptil no implementa Vacunable, hacemos este if para atrapar 
                        // a los pacientes que no se pueden vacunar con instanceof
                        if (! (vacunando instanceof Vacunable)) { 
                            throw new VacunaNoAplicableException(vacunando.especie() + " no se puede vacunar en esta clinica");
                        }
                        //Si no entra en el if, lo vacunamos con
                        Vacunable v = (Vacunable) vacunando; //Convertimos el animal a vacunable 
                        //Ya que la clase animal(Padre) no implementa la inerfaz vacunable
                        //Y es por ello que antes mandamos al excepcion  
                        System.out.println(v.aplicarVacuna()); //Aplicamos vacuna y mostramos el String
                        break;
                    case 5:
                        System.out.print("Id del animal: ");
                        String idHosp = sc.next(); //Pedimos el id del animal
                        System.out.print("1-Internar, 2-Dar de alta: ");
                        int accion = sc.nextInt(); //Preguntamos que quiere hacer
                        //Como todo esta un try-catch si ingresa una letra se va a cachar
                        Animal hospitalizando = pacientes.get(idHosp);
                        //Con el id del paciente, lo buscamos en nuestra lista pacientes
                        //Y lo guardamos en una varible temp
                        if (hospitalizando == null) { //Si nuestra varible temp esta vacia 
                            throw new AnimalNoRegistradoException(idHosp);//Quiere decir que no esta registrado el paciente
                        } //Le mandamos esta excepcion
                        //Si el paciente que tenemos no implementa en su clase Hospitalizable
                        if (!(hospitalizando instanceof Hospitalizable)) { //Entra en el if y le manda una Excepcion
                            throw new VacunaNoAplicableException(hospitalizando.especie() + " no se puede hospitalizar aqui");
                        }
                        //Convertimos a nuestro paciente en hospitalizable 
                        Hospitalizable h = (Hospitalizable) hospitalizando;
                        //Apartir de la opcion que ingreso el usuario, hacemos tal accion
                        if (accion == 1) {
                            h.internar();
                        } else if (accion == 2) {
                            h.darDeAlta();
                        } else {
                            System.out.println("Error: opcion invalida");
                        }
                        break;
                    case 6:
                        System.out.println("Id del animal: "); //Pedimos el id del animal
                        String idInfo = sc.next();
                        Animal mosInfo = pacientes.get(idInfo);
                        //Con el id del paciente, lo buscamos en nuestra lista pacientes
                        //Y lo guardamos en una varible temp
                        if (mosInfo == null) {
                            //Si en nuestra varible donde guardamos al animal que buscamos
                            throw new AnimalNoRegistradoException(idInfo); //No hay nd
                            //No se registro al Animal y le mandamos esta excepcion
                        }
                        System.out.println(mosInfo); // Llama automaticamente a toString para mostrar la info del paciente
                        System.out.println("Sonido: " + mosInfo.emitirSonido());
                        //Mostramos tambien la info del dueño
                        //Su telefono y el nombre que lo guardamos en una lista 
                        System.out.println("Telefono del dueño: " + mosInfo.getTelefono() + ". Nombre: " + duenos.get(mosInfo.getTelefono()));
                        break;
                    case 7:
                        System.out.print("Id del animal: "); //Pedimos el id del animal
                        String idTotal = sc.next();
                        Animal calTotal = pacientes.get(idTotal);
                        //Con el id del paciente, lo buscamos en nuestra lista pacientes
                        //Y lo guardamos en una varible temp
                        if (calTotal == null) {
                            //Si en nuestra varible donde guardamos al animal que buscamos
                            throw new AnimalNoRegistradoException(idTotal);
                            //No hay nd, no se registro al Animal y le mandamos esta excepcion
                        }
                        //Mostramos el total de la consulta y el total a pagar
                        System.out.println("Consulta: $" + calTotal.calcularCostoConsulta());
                        System.out.println("Total a pagar: $" + calTotal.calcularTotal());
                        break;
                    case 8:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Error: opción no valida...");
                        break;
                }
            //Aquí estan todos los caches de todo lo que puede salir mal(Ingresan datos erroneos, no se puede hacer cosas, ect.)
            } catch (InputMismatchException e) { //Si le escribe letras donde va un numero
                System.out.println("Error: debes escribir un numero valido.");
                sc.nextLine(); //Esto es para limpiar lo que quedó mal escrito
            } catch (IllegalArgumentException e) { // Datos invalidos de los setters, constructores (edad negativa, etc.)
                System.out.println("Dato invalido: " + e.getMessage());
            } catch (AnimalNoRegistradoException | CitaDuplicadaException | VacunaNoAplicableException e) {
                //Estas son las excepciones propias de la veterinaria
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}