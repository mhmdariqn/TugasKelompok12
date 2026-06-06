public class TimEsports {
    private String nama_tim;
    private int jumlah_pemain;
    private int jumlah_kemenangan;
    private double hadiah;

    // Constructor default
    public TimEsports() {}

    // Constructor lengkap
    public TimEsports(String nama_tim, int jumlah_pemain, int jumlah_kemenangan, double hadiah) {
        this.nama_tim = nama_tim;
        this.jumlah_pemain = jumlah_pemain;
        this.jumlah_kemenangan = jumlah_kemenangan;
        this.hadiah = hadiah;
    }

    // Getter
    public String getNama_tim() { return nama_tim; }
    public int getJumlah_pemain() { return jumlah_pemain; }
    public int getJumlah_kemenangan() { return jumlah_kemenangan; }
    public double getHadiah() { return hadiah; }

    // Setter
    public void setNama_tim(String nama_tim) { this.nama_tim = nama_tim; }
    public void setJumlah_pemain(int jumlah_pemain) { this.jumlah_pemain = jumlah_pemain; }
    public void setJumlah_kemenangan(int jumlah_kemenangan) { this.jumlah_kemenangan = jumlah_kemenangan; }
    public void setHadiah(double hadiah) { this.hadiah = hadiah; }

    // Method tampilData
    public void tampilData() {
        System.out.println("Nama Tim        : " + nama_tim);
        System.out.println("Jumlah Pemain   : " + jumlah_pemain);
        System.out.println("Jumlah Kemenangan: " + jumlah_kemenangan);
        System.out.printf("Hadiah          : Rp %,.0f%n", hadiah);
        System.out.println("----------------------------");
    }
}