class MobilSport extends Mobil {
    int kecepatanMax;

    public MobilSport(String merk, String warna, String tipe, int kecepatanMax) {
        super(merk, warna, tipe);
        this.kecepatanMax = kecepatanMax;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kecepatan Max : " + kecepatanMax + " km/jam");
    }
}