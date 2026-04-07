import java.util.HashMap;
import java.util.Scanner;

abstract class Student {
    protected String nama;
    protected long saldo;

    public Student(String nama) {
        this.nama = nama;
        this.saldo = 0;
    }

    public abstract String getTipe();

    public abstract void ambil(long jumlah);

    public void simpan(long jumlah) {
        this.saldo += jumlah;
    }

    public String getNama() {
        return this.nama;
    }

    public long getSaldo() {
        return this.saldo;
    }
}

class Reguler extends Student {
    public Reguler(String nama) {
        super(nama);
    }

    @Override
    public String getTipe() {
        return "REGULER";
    }

    @Override
    public void ambil(long jumlah) {
        this.saldo -= jumlah;
    }
}

class Beasiswa extends Student {
    public Beasiswa(String nama) {
        super(nama);
    }

    @Override
    public String getTipe() {
        return "BEASISWA";
    }

    @Override
    public void ambil(long jumlah) {
        this.saldo -= (jumlah);
    }
}

public class Tabungan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Student> students = new HashMap<>();

        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine().trim();
            String[] tokens = line.split(" ");
            String command = tokens[0];

            if (command.equals("CREATE")) {
                String tipe = tokens[1];
                String nama = tokens[2];

                if (students.containsKey(nama)) {
                    System.out.println("Akun sudah terdaftar");
                } else {
                    Student student;
                    if (tipe.equals("REGULER")) {
                        student = new Reguler(nama);
                    } else {
                        student = new Beasiswa(nama);
                    }
                    students.put(nama, student);
                    System.out.println(tipe + " " + nama + " berhasil dibuat");
                }
            } else if (command.equals("SAVE")) {
                String nama = tokens[1];
                long jumlah = Long.parseLong(tokens[2]);

                if (!students.containsKey(nama)) {
                    System.out.println("Akun tidak ditemukan");
                } else {
                    Student student = students.get(nama);
                    student.simpan(jumlah);
                    System.out.println("Saldo " + nama + ": " + student.getSaldo());
                }
            } else if (command.equals("TAKE")) {
                String nama = tokens[1];
                long jumlah = Long.parseLong(tokens[2]);

                if (!students.containsKey(nama)) {
                    System.out.println("Akun tidak ditemukan");
                } else {
                    Student student = students.get(nama);

                    long take;
                    if (student.getTipe().equals("BEASISWA")) {
                        take = jumlah - 1000;
                    } else {
                        take = jumlah;
                    }

                    if (student.getSaldo() < take) {
                        System.out.println("Saldo " + nama + " tidak cukup");
                    } else {
                        student.ambil(take);
                        System.out.println("Saldo " + nama + ": " + student.getSaldo());
                    }
                }
            } else if (command.equals("CHECK")) {
                String nama = tokens[1];

                if (!students.containsKey(nama)) {
                    System.out.println("Akun tidak ditemukan");
                } else {
                    Student student = students.get(nama);
                    System.out.println(nama + " | " + student.getTipe() + " | saldo: " + student.getSaldo());
                }
            }
        }

        scanner.close();
    }
}
