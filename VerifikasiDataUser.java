import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class VerifikasiDataUser {

    // 2. Fungsi untuk membuat hash MD5 dari data user
    public static String buatHashMD5(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(data.getBytes());
            
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== Input Data Awal =====
        // 1. Menerima input data user
        System.out.println("=== Input Data Awal User ===");
        System.out.print("Nama   : ");
        String nama = input.nextLine();
        
        System.out.print("Email  : ");
        String email = input.nextLine();
        
        System.out.print("No HP  : ");
        String nohp = input.nextLine();

        // Gabungkan data
        String dataAwal = nama + email + nohp;

        // 3. Menyimpan hash awal
        String hashAwal = buatHashMD5(dataAwal);
        System.out.println("\nHash MD5 Awal : " + hashAwal);

        // ===== Input Data Baru =====
        // 4. Menerima input data baru
        System.out.println("\n=== Input Data Baru User ===");
        System.out.print("Nama   : ");
        String namaBaru = input.nextLine();
        
        System.out.print("Email  : ");
        String emailBaru = input.nextLine();
        
        System.out.print("No HP  : ");
        String nohpBaru = input.nextLine();

        // Gabungkan data baru
        String dataBaru = namaBaru + emailBaru + nohpBaru;

        // Hash baru
        String hashBaru = buatHashMD5(dataBaru);
        System.out.println("\nHash MD5 Baru : " + hashBaru);

        // ===== Perbandingan =====
        // 5. Membandingkan dan menampilkan hash lama dan hash baru
        System.out.println("\n=== Hasil Perbandingan ===");
        if (hashAwal.equals(hashBaru)) {
            // 6. Menampilkan status perubahan data
            System.out.println("Data TIDAK BERUBAH");
        } else {
            // 6. Menampilkan status perubahan data
            System.out.println("Data BERUBAH / DIMODIFIKASI");
        }

        input.close();
    }
}