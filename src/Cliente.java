import java.util.Random;

public class Cliente extends Thread{

    private Sportello sportello;
    private boolean serviti = false;


    public Cliente(Sportello sportello,String nome){
        super(nome);
        this.sportello=sportello;
    }

    @Override
    public void run() {
        try {
            if (!sportello.accedi()){
                System.out.println(getName()+" rinuncia");
                return;
            }

            serviti=true;
            System.out.println(getName()+" servito");

            Thread.sleep(2000+ (int)(Math.random()*2000) );

            sportello.lascia();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public boolean isServiti(){
        return serviti;
    }
}
