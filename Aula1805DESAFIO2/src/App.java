public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("MAIN");

    Desafio2 Desafio = new Desafio2 ();
    
    Desafio.titular = "Matheus";
    Desafio.saldo = 0.00; 

    Desafio.depositar(100);
    Desafio.sacar (150);
    Desafio.sacar(50);

    System.out.println("saldo atual:" + Desafio.saldo);
    
        
    }


    }
