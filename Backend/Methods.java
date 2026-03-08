class Methods{
    public static void main(String[] args) {
        Mythread1 mythread1 = new Mythread1();
        Mythread2 mythread2 = new Mythread2();
        mythread1.start();
        mythread2.start();
    }
}
class Mythread1 extends Thread{
    public void run(){
        for(int i=0; i<1000; i++){
            System.out.println(this.getName()+" is running: " + i);
        }
    }
}

class Mythread2 extends Thread{
    public void run(){
        for(int i=0; i<1000; i++){
            System.out.println(this.getName()+" is running: " + i);
        }

    }
}