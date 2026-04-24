//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        int serviti=0;
        int rinunce=0;

        Sportello sportello = new Sportello();

        Cliente[] clienti=new Cliente[8];

        for (int i=0; i<8; i++){
            clienti[i]= new Cliente(sportello, "Cliente-"+i);
            clienti[i].start();
        }
        for (int i=0; i<8; i++){
            clienti[i].join();
        }
        for (Cliente c : clienti){
            if (c.isServiti()){
                serviti++;
            }else{
                rinunce++;
            }
        }
        System.out.println("Serviti: "+serviti);
        System.out.println("Rinunce: "+rinunce);
    }
}