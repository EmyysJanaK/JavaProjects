class Methods{
    public static void main(String[] args) {
        Mythread1 mythread1 = new Mythread1();
        Mythread2 mythread2 = new Mythread2();
//        mythread1.start();
//        mythread2.start();
        Reverse reverse = new Reverse();
        reverse.reverseString("Hello World");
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
class Reverse{
    void reverseString(String string){
        StringBuilder reversed = new StringBuilder(string).reverse();
        System.out.println("Reversed string: " + reversed);
    }
    void reverseString2(String string){
        // optimal solution
        char[] charArray = string.toCharArray();
        int left = 0, right = charArray.length - 1;
        while (left < right) {
            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;
            left++;
            right--;
    }
}