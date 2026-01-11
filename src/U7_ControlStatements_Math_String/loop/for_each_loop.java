package U7_ControlStatements_Math_String.loop;

public class for_each_loop {
    static void main() {
        String[] array = new String[]{
                "Ram","Shyam","Rohan","Mohan","Sohan","Sita","Gita"
        };
        printArray(array);
        printArray_forEach(array);

    }

    public static void printArray(String[] array) {
        for(int i=0; i< array.length;i++){
          System.out.println(array[i]);
        }

    }

    public static void printArray_forEach(String[] array) {
        for(String name : array){
            System.out.println(name);
        }

    }
}
