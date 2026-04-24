public class Sportello {

    private int nCassieri=2;

    public synchronized boolean accedi() throws InterruptedException{
        if (nCassieri == 0){
            System.out.println(" sta aspettando l'accesso");
            wait(5000);
        }
        if (nCassieri > 0){
            nCassieri--;
            System.out.println( " accede allo sportello");
            return true;
        }else{
            return false;
        }
    }
    public synchronized void lascia() throws InterruptedException{
        nCassieri++;
        notifyAll();
    }

}
