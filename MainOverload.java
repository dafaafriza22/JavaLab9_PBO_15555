public class MainOverload {
    public static void main(String[] args) {
        System.out.println("Main method utama dipanggil");
        main("Praktikum PBO Lab 9"); 
    }

    public static void main(String arg1) {
        System.out.println("Main method dioverload (String): " + arg1);
    }
}