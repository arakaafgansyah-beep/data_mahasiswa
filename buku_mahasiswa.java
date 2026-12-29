public class buku_mahasiswa {
    private double jariJari;

    public buku_mahasiswa(double jariJari) {
        if (jariJari < 0) {
            System.out.println("Jari-jari tidak boleh negatif, diset ke 0.");
            this.jariJari = 0;
        } else {
            this.jariJari = jariJari;
        }
    }

    public double getJariJari() {
        return jariJari;
    }

    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public void tampil() {
        System.out.printf("Jari-jari : %.2f%n", jariJari);
        System.out.printf("Luas      : %.2f%n", luas());
        System.out.printf("Keliling  : %.2f%n", keliling());
    }
}