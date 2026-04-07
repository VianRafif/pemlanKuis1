import java.util.Scanner;

public class Moo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input Nama Sapi
        String namaSapi = "";
        while (true) {
            namaSapi = scanner.nextLine().trim();
            if (isValidName(namaSapi)) {
                break;
            } else {
                System.out.println("Mooo! Nama sapi harus pakai huruf, bukan angka atau simbol!");
            }
        }

        // Input Berat Sapi
        int berat = 0;
        while (true) {
            String inputBerat = scanner.nextLine().trim();
            try {
                berat = Integer.parseInt(inputBerat);
                if (berat >= 1) {
                    break;
                } else {
                    System.out.println("Sapi astral? Masukkan berat yang valid dulu, bestie!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Sapi astral? Masukkan berat yang valid dulu, bestie!");
            }
        }

        // Input Jenis Layanan
        String jenisLayanan = "";
        while (true) {
            jenisLayanan = scanner.nextLine().trim().toLowerCase();
            if (jenisLayanan.equals("spa") || jenisLayanan.equals("potong_kuku") || jenisLayanan.equals("grooming")) {
                break;
            } else {
                System.out.println("Pilih spa, potong_kuku, atau grooming! Sapi kamu mau dirawat apa, sih?");
            }
        }

        // Input Kelas Layanan
        String kelasLayanan = "";
        while (true) {
            kelasLayanan = scanner.nextLine().trim().toLowerCase();
            if (kelasLayanan.equals("reguler") || kelasLayanan.equals("vip")) {
                break;
            } else {
                System.out.println("Pilih reguler atau vip! Sapi kamu mau treatment sultan atau biasa aja?");
            }
        }

        // Perhitungan Biaya
        double hargaPerKg = 0;
        switch (jenisLayanan) {
            case "spa":
                hargaPerKg = 8000;
                break;
            case "potong_kuku":
                hargaPerKg = 6000;
                break;
            case "grooming":
                hargaPerKg = 10000;
                break;
        }

        double biayaDasar = berat * hargaPerKg;
        double diskon = (berat > 30) ? 0.1 * biayaDasar : 0;
        double tambahanVIP = (kelasLayanan.equals("vip")) ? 0.2 * biayaDasar : 0;
        double subtotal = biayaDasar - diskon + tambahanVIP;
        double pajak = 0.08 * subtotal;
        double total = subtotal + pajak;

        // Cek nama spesial
        boolean isSpecial = namaSapi.equalsIgnoreCase("Moo") || namaSapi.equalsIgnoreCase("Mooo")
                || namaSapi.equalsIgnoreCase("Moooo");
        if (isSpecial) {
            total = 0;
        }

        // Cetak Nota
        System.out.println("============= NOTA KLINIK SAPI =============");
        System.out.println("Nama Sapi: " + namaSapi);
        System.out.println("Berat: " + berat + " kg");
        System.out.println("Jenis Layanan: " + jenisLayanan);
        System.out.println("Kelas: " + kelasLayanan);
        System.out.printf("Biaya Dasar: Rp %.1f\n", biayaDasar);
        System.out.printf("Diskon: Rp %.1f\n", diskon);
        System.out.printf("Biaya Tambahan VIP: Rp %.1f\n", tambahanVIP);
        System.out.printf("Subtotal: Rp %.1f\n", subtotal);
        System.out.printf("Pajak: Rp %.1f\n", pajak);
        System.out.printf("Total Biaya: Rp %.1f\n", total);
        System.out.println("============================================");

        // Pesan Terima Kasih
        if (isSpecial) {
            System.out.println("Terima kasih, " + namaSapi + " ! Sapi spesial memang beda perlakuan~");
        } else {
            System.out.println("Terima kasih, " + namaSapi + " ! Semoga sapinya makin glow up.");
        }

        scanner.close();
    }

    private static boolean isValidName(String name) {
        if (name.isEmpty())
            return false;
        for (char c : name.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }
}
