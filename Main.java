import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Mobil> daftarMobil = new ArrayList<>();
        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== MENU KATALOG MOBIL ===");
            System.out.println("1. Tambah Mobil Sport");
            System.out.println("2. Tambah Mobil SUV");
            System.out.println("3. Tampilkan Semua Mobil");
            System.out.println("4. Edit Mobil");
            System.out.println("5. Hapus Mobil");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan;
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Input harus angka!");
                continue;
            }

            switch (pilihan) {

                case 1: // Tambah Sport
                    System.out.print("Merk  : ");
                    String merkS = input.nextLine();
                    System.out.print("Warna : ");
                    String warnaS = input.nextLine();
                    System.out.print("Tipe  : ");
                    String tipeS = input.nextLine();

                    int kecepatan;
                    while (true) {
                        try {
                            System.out.print("Kecepatan Max: ");
                            kecepatan = Integer.parseInt(input.nextLine());
                            break;
                        } catch (Exception e) {
                            System.out.println("❌ Harus angka!");
                        }
                    }

                    daftarMobil.add(new MobilSport(merkS, warnaS, tipeS, kecepatan));
                    System.out.println("✅ Mobil Sport ditambahkan!");
                    break;

                case 2: // Tambah SUV
                    System.out.print("Merk  : ");
                    String merkU = input.nextLine();
                    System.out.print("Warna : ");
                    String warnaU = input.nextLine();
                    System.out.print("Tipe  : ");
                    String tipeU = input.nextLine();

                    int kapasitas;
                    while (true) {
                        try {
                            System.out.print("Kapasitas: ");
                            kapasitas = Integer.parseInt(input.nextLine());
                            break;
                        } catch (Exception e) {
                            System.out.println("❌ Harus angka!");
                        }
                    }

                    daftarMobil.add(new MobilSUV(merkU, warnaU, tipeU, kapasitas));
                    System.out.println("✅ Mobil SUV ditambahkan!");
                    break;

                case 3: // Tampilkan
                    if (daftarMobil.isEmpty()) {
                        System.out.println("❗ Belum ada data.");
                    } else {
                        for (int i = 0; i < daftarMobil.size(); i++) {
                            System.out.println("\nIndex [" + i + "]");
                            daftarMobil.get(i).tampilkanInfo();
                        }
                    }
                    break;

                case 4: // EDIT
                    if (daftarMobil.isEmpty()) {
                        System.out.println("❗ Data kosong!");
                        break;
                    }

                    System.out.print("Masukkan index mobil yang mau diedit: ");
                    int indexEdit;
                    try {
                        indexEdit = Integer.parseInt(input.nextLine());
                    } catch (Exception e) {
                        System.out.println("❌ Harus angka!");
                        break;
                    }

                    if (indexEdit < 0 || indexEdit >= daftarMobil.size()) {
                        System.out.println("❌ Index tidak valid!");
                        break;
                    }

                    Mobil mobilEdit = daftarMobil.get(indexEdit);

                    System.out.print("Merk baru  : ");
                    String merkBaru = input.nextLine();
                    System.out.print("Warna baru : ");
                    String warnaBaru = input.nextLine();
                    System.out.print("Tipe baru  : ");
                    String tipeBaru = input.nextLine();

                    if (mobilEdit instanceof MobilSport) {
                        int kecepatanBaru;
                        while (true) {
                            try {
                                System.out.print("Kecepatan baru: ");
                                kecepatanBaru = Integer.parseInt(input.nextLine());
                                break;
                            } catch (Exception e) {
                                System.out.println("❌ Harus angka!");
                            }
                        }

                        daftarMobil.set(indexEdit,
                                new MobilSport(merkBaru, warnaBaru, tipeBaru, kecepatanBaru));

                    } else if (mobilEdit instanceof MobilSUV) {
                        int kapasitasBaru;
                        while (true) {
                            try {
                                System.out.print("Kapasitas baru: ");
                                kapasitasBaru = Integer.parseInt(input.nextLine());
                                break;
                            } catch (Exception e) {
                                System.out.println("❌ Harus angka!");
                            }
                        }

                        daftarMobil.set(indexEdit,
                                new MobilSUV(merkBaru, warnaBaru, tipeBaru, kapasitasBaru));
                    }

                    System.out.println("✅ Data berhasil diubah!");
                    break;

                case 5: // HAPUS
                    if (daftarMobil.isEmpty()) {
                        System.out.println("❗ Data kosong!");
                        break;
                    }

                    System.out.print("Masukkan index mobil yang mau dihapus: ");
                    int indexHapus;
                    try {
                        indexHapus = Integer.parseInt(input.nextLine());
                    } catch (Exception e) {
                        System.out.println("❌ Harus angka!");
                        break;
                    }

                    if (indexHapus < 0 || indexHapus >= daftarMobil.size()) {
                        System.out.println("❌ Index tidak valid!");
                        break;
                    }

                    daftarMobil.remove(indexHapus);
                    System.out.println("🗑️ Data berhasil dihapus!");
                    break;

                case 0:
                    jalan = false;
                    break;

                default:
                    System.out.println("❌ Menu tidak tersedia!");
            }
        }

        input.close();
        System.out.println("Program selesai.");
    }
}