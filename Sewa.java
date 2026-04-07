
import java.util.HashMap;
import java.util.Scanner;

abstract class Vehicle {
    protected String kode;
    protected String nama;
    protected double harga;
    protected boolean status = true; // true = tersedia, false = disewa

    public Vehicle(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public abstract void rent(int hari, boolean promo);

    public abstract String getType();
}

class Car extends Vehicle {
    public Car(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public void rent(int hari, boolean promo) {
        double total = this.harga * hari;
        if (promo) {
            total -= 20000;
            if (total < 0)
                total = 0;
        }
        this.status = false;
        System.out.println("Total sewa " + kode + ": " + (int) total);
    }

    @Override
    public String getType() {
        return "CAR";
    }
}

class Bike extends Vehicle {
    public Bike(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public void rent(int hari, boolean promo) {
        double total = this.harga * hari;
        if (promo) {
            total -= 10000;
            if (total < 0)
                total = 0;
        }
        this.status = false;
        System.out.println("Total sewa " + kode + ": " + (int) total);
    }

    @Override
    public String getType() {
        return "BIKE";
    }
}

public class Sewa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashMap<String, Vehicle> kendaraan = new HashMap<>();

        int n = input.nextInt();
        input.nextLine();

        for (int i = 0; i < n; i++) {
            String command = input.nextLine().trim();
            String[] parts = command.split("\\s+");
            String action = parts[0];

            if (action.equals("ADD")) {
                String jenis = parts[1];
                String kode = parts[2];
                String nama = parts[3];
                double harga = Double.parseDouble(parts[4]);

                if (kendaraan.containsKey(kode)) {
                    System.out.println("Kendaraan sudah terdaftar");
                } else {
                    Vehicle v;
                    if (jenis.equals("CAR")) {
                        v = new Car(kode, nama, harga);
                    } else {
                        v = new Bike(kode, nama, harga);
                    }
                    kendaraan.put(kode, v);
                    System.out.println(jenis + " " + kode + " berhasil ditambahkan");
                }
            } else if (action.equals("RENT")) {
                String kode = parts[1];
                int hari = Integer.parseInt(parts[2]);
                boolean promo = parts.length > 3 && parts[3].equals("PROMO");

                if (!kendaraan.containsKey(kode)) {
                    System.out.println("Kendaraan tidak ditemukan");
                } else {
                    Vehicle v = kendaraan.get(kode);
                    if (!v.status) {
                        System.out.println("Kendaraan sedang disewa");
                    } else {
                        v.rent(hari, promo);
                    }
                }
            } else if (action.equals("RETURN")) {
                String kode = parts[1];

                if (!kendaraan.containsKey(kode)) {
                    System.out.println("Kendaraan tidak ditemukan");
                } else {
                    Vehicle v = kendaraan.get(kode);
                    if (v.status) {
                        System.out.println("Kendaraan belum disewa");
                    } else {
                        v.status = true;
                        System.out.println(kode + " berhasil dikembalikan");
                    }
                }
            } else if (action.equals("DETAIL")) {
                String kode = parts[1];

                if (!kendaraan.containsKey(kode)) {
                    System.out.println("Kendaraan tidak ditemukan");
                } else {
                    Vehicle v = kendaraan.get(kode);
                    String statusStr = v.status ? "TERSEDIA" : "DISEWA";
                    System.out.printf("%s | %s | %s | harga: %.0f | status: %s%n", v.kode, v.getType(), v.nama, v.harga,
                            statusStr);
                }
            } else if (action.equals("COUNT")) {
                System.out.println("Total kendaraan: " + kendaraan.size());
            }
        }

        input.close();
    }
}
