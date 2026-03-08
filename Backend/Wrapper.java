import java.util.ArrayList;

class Wrapper{
    public static void main(String[] args) {
        // 1. Autoboxing
        char c = 'A';
        Character charObj = c; // Autoboxing: char to Character
        System.out.println("Autoboxing: char '" + c + "' to Character object: " + charObj);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10); // Autoboxing: int to Integer
        numbers.add(20);
        System.out.println("Autoboxing: Adding int values to ArrayList<Integer>: " + numbers);


        // 2. Unboxing
        char charPrimitive = charObj;
        int numPrimitive = numbers.get(0);
        System.out.println(numPrimitive + charObj.hashCode());
    }
}