package id.ac.polinema.polimorfisme.zombie;

public class MainTugas3 {
    public static void main(String[] args) {
        System.out.println("=== Pembuktian Tugas 3 ===");

        // Baris 1: OK
        Zombie z = new WalkingZombie(100, 1);
        System.out.println("1. Zombie z = new WalkingZombie(100, 1); -> BERHASIL");

        // Baris 2: OK
        Destroyable d = z;
        System.out.println("2. Destroyable d = z; -> BERHASIL");

        // Baris 3: Error Kompilasi jika diaktifkan (incompatible types: Destroyable cannot be converted to Zombie)
        // Zombie z2 = d;
        System.out.println("3. Zombie z2 = d; -> ERROR KOMPILASI (incompatible types)");

        // Baris 4: OK (explicit casting)
        Zombie z3 = (Zombie) d;
        System.out.println("4. Zombie z3 = (Zombie) d; -> BERHASIL");

        // Baris 5: Error Kompilasi jika diaktifkan (Zombie is abstract; cannot be instantiated)
        // Zombie z4 = new Zombie(100, 1);
        System.out.println("5. Zombie z4 = new Zombie(100, 1); -> ERROR KOMPILASI (Zombie is abstract)");

        // Baris 6: Error Kompilasi jika diaktifkan (Plant cannot be converted to Destroyable)
        // Destroyable d2 = new Plant();
        System.out.println("6. Destroyable d2 = new Plant(); -> ERROR KOMPILASI (Plant tidak implements Destroyable)");

        // Baris 7: OK
        Zombie z5 = new JumpingZombie(100, 2);
        System.out.println("7. Zombie z5 = new JumpingZombie(100, 2); -> BERHASIL");

        // Baris 8: Lolos kompilasi tapi ClassCastException saat runtime
        try {
            WalkingZombie w = (WalkingZombie) z5;
            System.out.println("8. WalkingZombie w = (WalkingZombie) z5; -> BERHASIL");
        } catch (ClassCastException ex) {
            System.out.println("8. WalkingZombie w = (WalkingZombie) z5; -> RUNTIME ERROR (" + ex.getMessage() + ")");
        }
    }
}