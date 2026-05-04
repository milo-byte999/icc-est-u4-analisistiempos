public class App {
    public static void main(String[] args) throws Exception {

    }

    public int[] generate(int size){
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            int numero = (int)(Math.random()*10000);
            array[i] = numero;
        }
        return array;
    }
}
