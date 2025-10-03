class Hewan {
    public void suara() { // Metode untuk di-Override
        System.out.println("Hewan membuat suara yang umum.");
    }
    
    // Method Overloading di kelas induk (Meskipun biasanya lebih sering di subclass)
    public void makan(String jenisMakanan) {
        System.out.println("Hewan makan " + jenisMakanan);
    }
    
    public void makan(String jenisMakanan, int porsi) { // Overloaded method
        System.out.println("Hewan makan " + jenisMakanan + " sebanyak " + porsi + " kali.");
    }
}