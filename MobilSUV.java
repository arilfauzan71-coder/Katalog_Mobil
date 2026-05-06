class MobilSUV extends Mobil {
    int kapasitas;

    public MobilSUV(String merk, String warna, String tipe, int kapasitas) {
        super(merk, warna, tipe);
        this.kapasitas = kapasitas;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kapasitas : " + kapasitas + " orang");
    }
}