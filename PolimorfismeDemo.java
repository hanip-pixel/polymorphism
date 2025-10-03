public class PolimorfismeDemo {
    public static void main(String[] args) {
        
        // Demonstrasi Overloading (Polimorfisme Statis)
        System.out.println("--- Method Overloading ---");
        Hewan h = new Hewan();
        h.makan("daging");
        h.makan("biji-bijian", 2);
        
        Kucing k = new Kucing();
        k.makan(1);
        k.makan("ikan");
        
        System.out.println("\n--- Method Overriding (Polimorfisme Dinamis) ---");
        
        Hewan hewan1 = new Hewan();
        Hewan hewan2 = new Kucing();

        hewan1.suara();
        hewan2.suara();
    }
}