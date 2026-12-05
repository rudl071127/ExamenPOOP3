package examen;

//Interfaz Vacunable 
interface Vacunable {
    String aplicarVacuna() throws VacunaNoAplicableException; //Este metodo puede lanzar una Exepcion propia de la 
    boolean estaVacunado(); //Metodos de la interfaz
} 

// interfaz Hospitalizable
interface Hospitalizable {
    void internar(); //Metodos de la interfaz
    void darDeAlta();
    boolean estaInternado();
}

//Clase Excepcion propia de excepciones de la veterinaria
//Se extiende de exception que es la clase padre
//Crear una excepcion y la usamos para una excepcion propia del proyceto
class VacunaNoAplicableException extends Exception {
    public VacunaNoAplicableException(String mensaje) {
        super(mensaje);
    }
}

// Clase Animal Padre(Abstrac)
abstract class Animal{
    //Atributos de la clase padre(Abstrac)
    private String id;
    private String nombre;
    private int edad;
    private double peso;
    private String duenoNom;
    private String telefono;
    //Constructor de la clase padre
    public Animal(String id, String nombre, int edad, double peso, String duenoNom, String telefono){
        if (nombre == null || nombre.trim().isEmpty()) {    //Se revisa si el nombre esta null  o vacio
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (edad < 0) { //Se revisa que la edad que ingreso no sea 0
            throw new IllegalArgumentException("La edad no puede ser menor a 0");
        }
        if (peso <= 0) { //Se revisa que el peso no sea menor a 0
            throw new IllegalArgumentException("El peso no puede ser menor a 0");
        } 
        if (duenoNom == null || duenoNom.trim().isEmpty()) {    //Se revisa si el nombre del dueño esta null  o vacio
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        if (telefono == null || telefono.trim().isEmpty()) {    //Se revisa si el telefono del dueño esta null  o vacio
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.id = id;  // Si todo se ingreso correctamente se crea el objeto
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.duenoNom = duenoNom;
        this.telefono = telefono;
    }
    //Setter de los atributos de la clase
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) { //Igual se revisa que el nomnre no este null o vacia
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }
    public void setEdad(int edad) {
        if (edad < 0) { //Se revisa que la edad que ingreso no sea 0
            throw new IllegalArgumentException("La edad no puede ser menor a 0");
        }
        this.edad = edad;
    }
    public void setPeso(double peso){
        if (peso <= 0){ //Se revisa que el peso del perro no sea menor 0
            throw new IllegalArgumentException("El peso no puede ser menor a 0");
        }
        this.peso = peso;
    }
    public void setDuenoNom(String duenoNom) {
        if (duenoNom == null || duenoNom.trim().isEmpty()) {    //Se revisa si el nombre del dueño esta null  o vacio
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        this.duenoNom = duenoNom;
    }
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {    //Se revisa si el telefono del dueño esta null  o vacio
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        this.telefono = telefono;
    }

    //Getter de los atributos de la clase
    public String getId(){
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

    //Metodos abtractos de la clase padre
    public abstract String emitirSonido();
    public abstract double calcularCostoConsulta(); //Calcula solo el costo de la consulta
    public abstract String especie();
    public abstract double calcularTotal(); //Calcula el total, extras + costo de la consulta
    public String toString() { //Metodo abstracto de la clase padre que va a retornar un String
        return "Id: " + id + ". Especie: " + especie() + ". Nombre: " + nombre + ". Edad: " + edad + ". Peso: " + peso + "kg. Dueño: " + duenoNom;
    }
}

//Clase Perro hija de Animal 
class Perro extends Animal implements Vacunable, Hospitalizable{
    // Atributos de la clase Perro-hija
    private boolean vacunado; //Estos atributos nos van a ayudar para usar las interfaces
    private boolean internado;
    
    //Construtor de la clase hija
    public Perro(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        super(id, nombre, edad, peso, duenoNom, telefono);
    }

    //Metodos que hereda de la clase padre
    @Override public String emitirSonido(){
        return "Gua-Gua"; //Regresa un String del sonido que hace el perro
    }
    @Override public String especie(){ 
        return "Perro"; //Regresa un String de la especie del perro
    }
    @Override public double calcularCostoConsulta(){ 
        double costo = 300; //$300 es el costo fijo por perro
        if(getPeso() > 30){ //Pero si el perro es muy grande pesa mas 30Kg
            costo += 100; //Se suman $100 mas
        } 
        return costo;
    }
    @Override
    public double calcularTotal(){
        double total = calcularCostoConsulta(); //Es el costo de la consulta
        if(vacunado){//Si se vacuno se suman $250 como extra
            total += 250;
        }
        if(internado){ //Si esta internado se suman $600
            total += 600;
        }
        return total;
    }
    //Metodos que debe implementar por la interfaz Vacunable
    @Override
    public String aplicarVacuna() throws VacunaNoAplicableException { //Este metdo puede mandar la Excepcion que creamos propia de la veterinaria
        if (vacunado) { // Si esta vacunado no se puede volver a vacunar
            throw new VacunaNoAplicableException(getNombre() + " ya esta vacunado.");
        } 
        vacunado = true; //Si aun no esta vacunado se vacuna y se pone true la varible de vacunado
        return "Vacuna anti rabia aplicada a " + getNombre(); //Y le devolvemos el String del metodo
    }
    @Override public boolean estaVacunado(){  //Este metodo solo regresa si esta vacunado o no
        return vacunado; 
    }
    //Metodos que debe implementar por la interfaz Hozpitalizable
    @Override public void internar(){ //Metodo para internar
        internado = true; //Se pone true internado. Porque esta internado
        System.out.println(getNombre() + " esta internado.");
    }
    @Override public void darDeAlta(){ //Metodo para dar de alta
        internado = false; //Se pone false internado. Porque ya esta dado de alta
        System.out.println(getNombre() + " esta dado de alta.");
    }
    @Override public boolean estaInternado(){ //Metodo para regresar si esta internado o no
        return internado; 
    }
}

//Clase Gato hija de Animal
class Gato extends Animal implements Vacunable, Hospitalizable{
    // Atributos de la clase Gato-hija
    private boolean vacunado; //Estos atributos nos van a ayudar para usar las interfaces
    private boolean internado;
    
    //Construtor de la clase hija
    public Gato(String id, String nombre, int edad, double peso, String duenoNom, String telefono) {
        super(id, nombre, edad, peso, duenoNom, telefono);
    }

    //Metodos que hereda de la clase padre
    @Override public String emitirSonido(){
        return "Miau-Miau"; //Regresa un String del sonido que hace el gato
    }
    @Override public String especie(){ 
        return "Gato"; //Regresa un String de la especie del gato
    }
    @Override public double calcularCostoConsulta(){ 
        double costo = 250; //$250 es el costo fijo por gato
        if(getPeso() > 7){ //Pero si el gato es muy grande pesa mas 7Kg
            costo += 50; //Se suman $50 mas
        } 
        return costo;
    }
    @Override
    public double calcularTotal(){
        double total = calcularCostoConsulta(); //Es el costo de la consulta
        if(vacunado){//Si se vacuno se suman $200 como extra
            total += 200;
        }
        if(internado){ //Si esta internado se suman $500
            total += 500;
        }
        return total;
    }
    //Metodos que debe implementar por la interfaz Vacunable
    @Override
    public String aplicarVacuna() throws VacunaNoAplicableException { //Este metdo puede mandar la Excepcion que creamos propia de la veterinaria
        if (vacunado) { // Si esta vacunado no se puede volver a vacunar
            throw new VacunaNoAplicableException(getNombre() + " ya esta vacunado.");
        } 
        vacunado = true; //Si aun no esta vacunado se vacuna y se pone true la varible de vacunado
        return "Vacuna anti rabia aplicada a " + getNombre(); //Y le devolvemos el String del metodo
    }
    @Override public boolean estaVacunado(){  //Este metodo solo regresa si esta vacunado o no
        return vacunado; 
    }
    //Metodos que debe implementar por la interfaz Hozpitalizable
    @Override public void internar(){ //Metodo para internar
        internado = true; //Se pone true internado. Porque esta internado
        System.out.println(getNombre() + " esta internado.");
    }
    @Override public void darDeAlta(){ //Metodo para dar de alta
        internado = false; //Se pone false internado. Porque ya esta dado de alta
        System.out.println(getNombre() + " esta dado de alta.");
    }
    @Override public boolean estaInternado(){ //Metodo para regresar si esta internado o no
        return internado; 
    }
}

public class ExamenPOOP3{
    public static void main(String[] args) {
        
    }
}