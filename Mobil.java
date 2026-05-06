class Mobil {
    String merk;
    String warna;
    String tipe;

    public Mobil(String merk, String warna, String tipe) {
        this.merk = merk;
        this.warna = warna;
        this.tipe = tipe;
    }

    public void tampilkanInfo() {
        System.out.println("Merk  : " + merk);
        System.out.println("Warna : " + warna);
        System.out.println("Tipe  : " + tipe);
    }
}