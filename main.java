import java.util.Scanner;

class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double daya, waktu, energi, biaya;
        double tarif = 1444.70;
        int pilihan;

        System.out.println("==================================");
        System.out.println(" KALKULATOR DAYA HP DAN LAPTOP");
        System.out.println("==================================");

        do {
            System.out.println("\nMENU PERANGKAT");
            System.out.println("1. Handphone");
            System.out.println("2. Laptop");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            if (pilihan == 1 || pilihan == 2) {

                System.out.print("Daya charger (Watt): ");
                daya = input.nextDouble();

                System.out.print("Lama pengisian (Jam): ");
                waktu = input.nextDouble();

                if (daya > 0 && waktu > 0) {

                    energi = daya * waktu / 1000;
                    biaya = energi * tarif;

                    System.out.println("\n===== HASIL PERHITUNGAN =====");

                    System.out.println("Perangkat: " +
                        (pilihan == 1 ? "Handphone" : "Laptop"));

                    System.out.println("Daya charger: " + daya + " Watt");
                    System.out.println("Waktu pengisian: " + waktu + " Jam");

                    System.out.printf("Energi listrik: %.4f kWh%n", energi);
                    System.out.printf("Biaya pengisian: Rp %.2f%n", biaya);

                    System.out.println("=============================");

                } else {
                    System.out.println("Input harus lebih dari 0!");
                }

            } else if (pilihan == 3) {
                System.out.println("Program selesai. Terima kasih!");
            } else {
                System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 3);

        input.close();
    }
}
