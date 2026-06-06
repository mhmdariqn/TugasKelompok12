public class App {
    public static void main(String[] args) throws Exception {

        // Array of objects
        TimEsports[] tim = new TimEsports[5];

        // Isi data (hadiah = 2 digit terakhir NIM × 100.000)
        tim[0] = new TimEsports("RRQ",       5, 18, 52 * 100000);
        tim[1] = new TimEsports("EVOS",      5, 12, 25 * 100000);
        tim[2] = new TimEsports("ONIC",      5, 22, 67 * 100000);
        tim[3] = new TimEsports("Bigetron",  5, 30, 95 * 100000);
        tim[4] = new TimEsports("Alter Ego", 5,  8, 12 * 100000);

        // ================================
        // Tampilkan semua data
        // ================================
        System.out.println("===== DATA SELURUH TIM ESPORTS =====");
        for (TimEsports t : tim) {
            t.tampilData();
        }

        // ================================
        // Sorting hadiah terbesar ke terkecil (Bubble Sort)
        // ================================
        for (int i = 0; i < tim.length - 1; i++) {
            for (int j = 0; j < tim.length - 1 - i; j++) {
                if (tim[j].getHadiah() < tim[j + 1].getHadiah()) {
                    TimEsports temp = tim[j];
                    tim[j]         = tim[j + 1];
                    tim[j + 1]     = temp;
                }
            }
        }

        // ================================
        // Tampilkan peringkat
        // ================================
        System.out.println("===== PERINGKAT TIM BERDASARKAN HADIAH =====");
        for (int i = 0; i < tim.length; i++) {
            System.out.printf("Peringkat %d : %-12s - Rp %,.0f%n",
                i + 1,
                tim[i].getNama_tim(),
                tim[i].getHadiah());
        }

        // ================================
        // Tim dengan hadiah terbesar
        // ================================
        System.out.println("\n===== TIM DENGAN HADIAH TERBESAR =====");
        tim[0].tampilData();
    }
}