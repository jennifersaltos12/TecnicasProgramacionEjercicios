
/**
 *
 * @jennifer Saltos
 */
public class TareaTecnicasProgramacion {
 //Abstraccion 
   abstract class Animal{ 
//Encapsulacion  
       private String nombre;
        public Animal(String nombre){
            this.nombre = nombre;
        }
        
        public String getNombre(){
       return nombre;
       }
        public abstract void hacerSonido();
 //Abstraccion 
        
        public void dormir() {
        System.out.println(this.getNombre() + " esta durmiendo.");
    }
 }
    //Herencia
   class Perro extends Animal {
       public Perro (String nombre){
           super (nombre);
       }
 //hacer sonido implemetar metodo 
 //Polimorfismo
       @Override 
    public void hacerSonido(){
        System.out.println(this.getNombre() + " dice: Guau Guau!");
    }
}
//ejecucion y demostracion 
    public static void main(String[] args){
      TareaTecnicasProgramacion tp = new TareaTecnicasProgramacion();      
        //creamos un objeto 
       //usamos los metodos
        Perro miPerro = tp.new Perro("Auron");
        miPerro.hacerSonido();
        miPerro.dormir();
  }
 }
