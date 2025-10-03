class Kucing extends Hewan {
    
    // 1. Method Overriding
    @Override // Anotasi ini opsional tapi disarankan
    public void suara() { 
        System.out.println("Kucing bersuara: Meong!");
    }
    
    // 2. Method Overloading (Overloading bisa terjadi di kelas mana saja)
    public void makan(int porsi) { // Overloaded method dengan jumlah parameter berbeda dari Hewan.makan(String)
        System.out.println("Kucing makan " + porsi + " porsi makanan kering.");
    }
}