public class InstrumentsTest {
    public static void main(String[] args) {

        Instruments gitar = new Instruments("Gitar Akustik", 1500000);
        Instruments piano = new Instruments("Piano", 8000000);

        System.out.println("=== Daftar Alat Musik ===");
        gitar.displayInfo();
        System.out.println();
        piano.displayInfo();
    }
}
